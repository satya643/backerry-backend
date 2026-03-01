CREATE TABLE roles (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(49) NOT NULL UNIQUE,
    created_at TIMESTAMP,
    updated_at TIMESTAMP
);