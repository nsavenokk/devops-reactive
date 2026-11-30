package ua.com.devopsreactive.devopsreactive.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.ReactiveUserDetailsService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.devopsreactive.devopsreactive.entity.RolesHasUsers;
import ua.com.devopsreactive.devopsreactive.entity.User;
import ua.com.devopsreactive.devopsreactive.repository.RoleRepository;
import ua.com.devopsreactive.devopsreactive.repository.RolesHasUsersRepository;
import ua.com.devopsreactive.devopsreactive.repository.UserRepository;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class UserService implements ReactiveUserDetailsService {

    private final UserRepository userRepository;
    private final RolesHasUsersRepository rolesHasUsersRepository;
    private final RoleRepository roleRepository;

    public Flux<GrantedAuthority> getAuthorities(Long userId) {
        return rolesHasUsersRepository.findRoleIdsByUserId(userId)
                .flatMap(roleId -> roleRepository.findById(roleId))
                .map(role -> role)
                .cast(GrantedAuthority.class);
    }

    @Override
    public Mono<UserDetails> findByUsername(String username) {
        return userRepository.findByUsername(username)
                .flatMap(user -> getAuthorities(user.getId())
                        .collectList()
                        .map(authorities -> {
                            user.setAuthorities(new HashSet<>(authorities));
                            return (UserDetails) user;
                        }));
    }

    public Mono<User> registerUser(User newUser) {
        newUser.setId(null);
        return userRepository.findByUsername(newUser.getUsername())
                .flatMap(existing -> Mono.<User>error(
                        new IllegalArgumentException("User already exists: " + newUser.getUsername())))
                .switchIfEmpty(Mono.defer(() -> userRepository.save(newUser)
                        .flatMap(savedUser -> roleRepository.findByName("ROLE_User")
                                .flatMap(role -> {
                                    RolesHasUsers link = new RolesHasUsers(null, role.getId(), savedUser.getId());
                                    return rolesHasUsersRepository.save(link).thenReturn(savedUser);
                                })
                                .switchIfEmpty(Mono.just(savedUser)))));
    }
}
