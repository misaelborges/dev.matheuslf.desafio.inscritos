CREATE TABLE tasks (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(150) NOT NULL,
    description TEXT,
    status VARCHAR(50) NOT NULL,
    priority VARCHAR(50) NOT NULL,
    due_date DATE,
    project_id BIGINT NOT NULL,
    active BOOLEAN NOT NULL DEFAULT true,

    CONSTRAINT fk_project FOREIGN KEY (project_id)
        REFERENCES projects(id)
);