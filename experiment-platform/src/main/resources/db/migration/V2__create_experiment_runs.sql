CREATE TABLE experiment_runs (
    id                    BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    experiment_id         BIGINT           NOT NULL REFERENCES experiments(id) ON DELETE CASCADE,
    run_number            INT              NOT NULL,
    throughput_mbps       DOUBLE PRECISION DEFAULT 0,
    total_retransmissions BIGINT           DEFAULT 0,
    avg_rtt_ms            DOUBLE PRECISION DEFAULT 0,
    duration_ms           BIGINT           DEFAULT 0,
    cwnd_trace            TEXT,
    completed_at          TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_runs_experiment_id ON experiment_runs(experiment_id);
