CREATE TABLE experiments (
    id              BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name            VARCHAR(255) NOT NULL,
    algorithm       VARCHAR(50)  NOT NULL,
    loss_rate       DOUBLE PRECISION DEFAULT 0,
    file_size_bytes BIGINT       NOT NULL,
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);
