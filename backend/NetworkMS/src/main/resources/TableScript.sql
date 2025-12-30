DROP DATABASE IF EXISTS linkedIn_network_db;
CREATE DATABASE linkedIn_network_db;
USE linkedIn_network_db;

-- =========================
-- CONNECTIONS (ACCEPTED)
-- =========================
CREATE TABLE connections (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    connected_user_id BIGINT NOT NULL,
    full_name VARCHAR(100),
    job_title VARCHAR(100),
    industry VARCHAR(50),
    location VARCHAR(50),
    profile_photo_url VARCHAR(255),
    connection_strength INT,
    last_active TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =========================
-- CONNECTION REQUESTS
-- =========================
CREATE TABLE connection_request (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    requester_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =========================
-- FOLLOWERS
-- =========================
CREATE TABLE follower (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    follower_id BIGINT NOT NULL,
    followed_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- =========================
-- CONNECTION CATEGORIES
-- =========================
CREATE TABLE connection_category (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    connection_id BIGINT NOT NULL,
    category_name VARCHAR(50)
);

-- =========================
-- DEMO DATA
-- =========================

-- Accepted connections
INSERT INTO connections
(user_id, connected_user_id, full_name, job_title, industry, location, profile_photo_url, connection_strength)
VALUES
(1, 2, 'Rahul Sharma', 'Software Engineer', 'IT', 'Bangalore', 'url1', 85),
(1, 3, 'Neha Gupta', 'Product Manager', 'IT', 'Bangalore', 'url2', 70),
(2, 3, 'Neha Gupta', 'Product Manager', 'IT', 'Bangalore', 'url2', 65),
(3, 4, 'Amit Verma', 'Data Scientist', 'IT', 'Hyderabad', 'url3', 60);

-- Pending connection requests
INSERT INTO connection_request
(requester_id, receiver_id, status)
VALUES
(4, 1, 'PENDING'),
(5, 1, 'PENDING');

-- Followers
INSERT INTO follower
(follower_id, followed_id)
VALUES
(1, 4),
(2, 1);

-- Categories
INSERT INTO connection_category
(user_id, connection_id, category_name)
VALUES
(1, 2, 'Colleagues'),
(1, 3, 'Recruiters');