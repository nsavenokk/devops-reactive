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
@Table("pipeline_runs")
public class PipelineRun {

    @Id
    private Long id;

    @Column("service_name")
    private String serviceName;

    private String branch;

    private String status;

    @Column("duration_seconds")
    private Integer durationSeconds;
}