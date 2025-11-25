PRAGMA foreign_keys = ON;

CREATE TABLE IF NOT EXISTS users (
  id INTEGER PRIMARY KEY,
  name TEXT NOT NULL,
  pin TEXT NOT NULL,
  account_id INTEGER,
  FOREIGN KEY(account_id) REFERENCES accounts(account_id)
);

CREATE TABLE IF NOT EXISTS accounts (
  account_id INTEGER PRIMARY KEY,
  type TEXT NOT NULL,
  balance REAL NOT NULL DEFAULT 0,
  meta REAL
);

CREATE TABLE IF NOT EXISTS transactions (
  id INTEGER PRIMARY KEY AUTOINCREMENT,
  account_id INTEGER NOT NULL,
  type TEXT NOT NULL,
  amount REAL NOT NULL,
  timestamp TEXT NOT NULL,
  FOREIGN KEY(account_id) REFERENCES accounts(account_id)
);

INSERT OR REPLACE INTO accounts(account_id, type, balance, meta) VALUES (2001, 'SAVINGS', 5000.00, 4.0);
INSERT OR REPLACE INTO accounts(account_id, type, balance, meta) VALUES (2002, 'CURRENT', 2500.00, 1000.0);

INSERT OR REPLACE INTO users(id, name, pin, account_id) VALUES (1001, 'Alice', '1111', 2001);
INSERT OR REPLACE INTO users(id, name, pin, account_id) VALUES (1002, 'Bob', '2222', 2002);
