CREATE TABLE IF NOT EXISTS students (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    email TEXT NOT NULL UNIQUE,
    course TEXT NOT NULL,
    fees REAL NOT NULL DEFAULT 0.00,
    created_at TEXT DEFAULT CURRENT_TIMESTAMP
);

INSERT OR IGNORE INTO students (name, email, course, fees) VALUES
('Aarav Sharma', 'aarav.demo@example.com', 'Java', 12000.00),
('Priya Verma', 'priya.demo@example.com', 'Python', 10000.00),
('Rahul Singh', 'rahul.demo@example.com', 'Full Stack', 15000.00);
