create table users (
                       id bigint generated always as identity primary key not null,
                       username varchar(100) unique not null,
                       password varchar(100) not null
);

create table roles (
                       id bigint generated always as identity primary key not null,
                       name varchar(100) unique not null
);

create table roles_has_users (
                                 id bigint generated always as identity primary key not null,
                                 user_id bigint not null,
                                 role_id bigint not null
);

ALTER TABLE roles_has_users
    ADD CONSTRAINT fk_user_id
        FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE;

ALTER TABLE roles_has_users
    ADD CONSTRAINT fk_role_id
        FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE;