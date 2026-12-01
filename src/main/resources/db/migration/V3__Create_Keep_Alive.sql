CREATE TABLE IF NOT EXISTS keep_alive (
    id        INT PRIMARY KEY,
    last_ping TIMESTAMPTZ NOT NULL
);