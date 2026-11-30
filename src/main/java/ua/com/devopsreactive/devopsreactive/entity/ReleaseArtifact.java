package ua.com.devopsreactive.devopsreactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReleaseArtifact {
    private Long id;
    private String artifactName;
    private String tag;
    private String registryUrl;
    private long sizeMb;
}