CREATE TABLE tasks (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    status task_status NOT NULL,
    priority task_priority NOT NULL,
    due_date DATE,
    project_id BIGINT NOT NULL,

    CONSTRAINT fk_project FOREIGN KEY (project_id)
        REFERENCES projects(id)
);