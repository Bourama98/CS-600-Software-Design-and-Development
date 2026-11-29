CREATE TABLE users (
                       id BIGSERIAL PRIMARY KEY,
                       username VARCHAR(50) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       role VARCHAR(20) NOT NULL DEFAULT 'VIEWER',
                       enabled BOOLEAN NOT NULL DEFAULT TRUE,
                       CONSTRAINT valid_role
                           CHECK (role IN ('VIEWER', 'EDITOR', 'ADMIN'))
);