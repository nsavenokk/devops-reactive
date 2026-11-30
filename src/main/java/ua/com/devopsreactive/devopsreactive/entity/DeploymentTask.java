package ua.com.devopsreactive.devopsreactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeploymentTask {
    private Long id;
    private String environment;
    private String version;
    private String deployedBy;
    private boolean approved;
}