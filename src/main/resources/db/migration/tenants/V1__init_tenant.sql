CREATE TABLE IF NOT EXISTS gym_member (
    id UUID PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT NOT NULL,
    joined_at TIMESTAMP DEFAULT now()
);
