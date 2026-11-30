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
@Table("release_artifacts")
public class ReleaseArtifact {

    @Id
    private Long id;

    @Column("artifact_name")
    private String artifactName;

    private String tag;

    @Column("registry_url")
    private String registryUrl;

    @Column("size_mb")
    private Double sizeMb;

    @Column("pipeline_run_id")
    private Long pipelineRunId;
}