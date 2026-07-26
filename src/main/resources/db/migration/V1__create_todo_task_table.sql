CREATE TYPE task_status AS ENUM ('ACTIVE', 'COMPLETED', 'CANCELLED');

CREATE TABLE todo_task (
    id              BIGSERIAL PRIMARY KEY,
    title           VARCHAR(255) NOT NULL,
    description     TEXT,
    start_date      DATE NOT NULL,
    goal_end_date   DATE,
    completion_date DATE,
    status          task_status NOT NULL DEFAULT 'ACTIVE',
    archived_at     TIMESTAMP,
    comments        TEXT,
    created_at      TIMESTAMP NOT NULL DEFAULT now(),
    updated_at      TIMESTAMP NOT NULL DEFAULT now(),

    CONSTRAINT chk_completion_consistency CHECK (
        (status = 'COMPLETED' AND completion_date IS NOT NULL) OR
        (status != 'COMPLETED' AND completion_date IS NULL)
    )
);