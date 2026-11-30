CREATE TABLE pipeline_runs (
                               id bigserial PRIMARY KEY,
                               service_name varchar(120) NOT NULL,
                               branch varchar(100) NOT NULL,
                               status varchar(50) NOT NULL,
                               duration_seconds integer NOT NULL
);

CREATE TABLE release_artifacts (
                                   id bigserial PRIMARY KEY,
                                   artifact_name varchar(150) NOT NULL,
                                   tag varchar(60) NOT NULL,
                                   registry_url varchar(255) NOT NULL,
                                   size_mb bigint NOT NULL,
                                   pipeline_run_id bigint,
                                   CONSTRAINT fk_artifact_pipeline
                                       FOREIGN KEY (pipeline_run_id) REFERENCES pipeline_runs(id)
);

CREATE TABLE deployment_tasks (
                                  id bigserial PRIMARY KEY,
                                  environment varchar(60) NOT NULL,
                                  version varchar(60) NOT NULL,
                                  deployed_by varchar(100) NOT NULL,
                                  approved boolean NOT NULL DEFAULT false,
                                  artifact_id bigint,
                                  CONSTRAINT fk_deployment_artifact
                                      FOREIGN KEY (artifact_id) REFERENCES release_artifacts(id)
);