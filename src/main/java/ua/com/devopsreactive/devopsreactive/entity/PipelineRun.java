package ua.com.devopsreactive.devopsreactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PipelineRun {
    private Long id;
    private String serviceName;
    private String branch;
    private String status;
    private int durationSeconds;
}