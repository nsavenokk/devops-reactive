package ua.com.devopsreactive.devopsreactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("deployment_tasks")
public class DeploymentTask {

    @Id
    private Long id;

    private String environment;

    private String version;

    @Column("deployed_by")
    private String deployedBy;

    private Boolean approved;

    @Column("artifact_id")
    private Long artifactId;
}