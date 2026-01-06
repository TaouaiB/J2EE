DROP DATABASE IF EXISTS minishop;
CREATE DATABASE minishop CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE minishop;

CREATE TABLE users (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  email VARCHAR(190) NOT NULL UNIQUE,
  password_hash VARCHAR(255) NOT NULL,
  full_name VARCHAR(120) NOT NULL,
  role ENUM('USER','ADMIN') NOT NULL DEFAULT 'USER',
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE products (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(140) NOT NULL,
  description TEXT NULL,
  price_cents INT NOT NULL,
  stock INT NOT NULL DEFAULT 0,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CHECK (price_cents >= 0),
  CHECK (stock >= 0)
);

CREATE INDEX idx_products_name ON products (name);

INSERT INTO users (email, password_hash, full_name, role) VALUES
  ('user@test.com', '937e8d5fbb48bd4949536cd65b8d35c426b80d2f830c5c308e2cdec422ae2244', 'Test User', 'USER'),
  ('admin@test.com', '2bb80d537b1da3e38bd30361aa855686bde0eacd7162fef6a25fe97bf527a25b', 'Admin User', 'ADMIN');

INSERT INTO products (name, description, price_cents, stock) VALUES
  ('Wireless Mouse', 'Ergonomic wireless mouse with adjustable DPI.', 2499, 120),
  ('Mechanical Keyboard', 'Compact mechanical keyboard with brown switches.', 7999, 60),
  ('USB-C Hub', '6-in-1 USB-C hub with HDMI and card reader.', 3999, 85),
  ('Noise-Cancelling Headphones', 'Over-ear headphones with active noise cancellation.', 12999, 40),
  ('27-inch Monitor', '27-inch IPS monitor with 1440p resolution.', 22999, 25),
  ('Laptop Stand', 'Aluminum laptop stand with adjustable height.', 2999, 150);
