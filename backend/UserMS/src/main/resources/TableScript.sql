CREATE DATABASE IF NOT EXISTS linkedin_user_db;
USE linkedin_user_db;

CREATE TABLE IF NOT EXISTS users (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   first_name VARCHAR(50) NOT NULL,
   last_name VARCHAR(50) NOT NULL,
   email VARCHAR(100) NOT NULL UNIQUE,
   password VARCHAR(255) NOT NULL,
   headline VARCHAR(255),
   job_title VARCHAR(100),
   location VARCHAR(100),
   summary TEXT,
   profile_photo_url VARCHAR(500),
   education VARCHAR(255),
   profile_setup_complete BOOLEAN DEFAULT FALSE,
   failed_login_attempts INT DEFAULT 0,
   last_failed_login_attempt DATETIME,
   account_locked_until DATETIME,
   created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
   INDEX idx_email (email),
   INDEX idx_created_at (created_at)
);

INSERT INTO users (

    first_name, last_name, email, password, headline, job_title, location, 

    summary, profile_photo_url, education, profile_setup_complete, 

    failed_login_attempts, account_locked_until

) VALUES 

(

    'Aarav', 'Sharma', 'aarav.sharma@example.com', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPG3IKiv1', 

    'Senior Java Developer | Microservices Enthusiast', 'Senior Software Engineer', 'Bangalore, India', 

    'Passionate backend developer with 5+ years of experience in building scalable microservices using Spring Boot and Kafka.', 

    'https://randomuser.me/api/portraits/men/1.jpg', 'B.Tech in Computer Science, IIT Bombay', TRUE, 

    0, NULL

),

(

    'Sarah', 'Jenkins', 'sarah.jenkins@example.com', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPG3IKiv1', 

    'Technical Recruiter @ TechGlobal | Hiring Top Talent', 'Technical Recruiter', 'London, UK', 

    'Connecting exceptional talent with world-class opportunities. Currently hiring for Full Stack and DevOps roles.', 

    'https://randomuser.me/api/portraits/women/2.jpg', 'MBA in HR, London Business School', TRUE, 

    0, NULL

),

(

    'David', 'Chen', 'david.chen@example.com', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPG3IKiv1', 

    'CS Student | Aspiring Data Scientist', NULL, 'San Francisco, USA', 

    'Junior at UC Berkeley loving everything about AI and Machine Learning. Looking for summer internships.', 

    'https://randomuser.me/api/portraits/men/3.jpg', 'BS in Computer Science, UC Berkeley', FALSE, 

    0, NULL

),

(

    'Priya', 'Patel', 'priya.patel@example.com', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPG3IKiv1', 

    'Product Manager | Ex-Google | Strategy & Growth', 'Product Manager', 'New York, USA', 

    'Product leader focused on user-centric design and data-driven decision making.', 

    'https://randomuser.me/api/portraits/women/4.jpg', 'MS in Management, NYU', TRUE, 

    0, NULL

),

(

    'Michael', 'Ross', 'michael.ross@example.com', '$2a$10$EixZaYVK1fsbw1ZfbX3OXePaWxn96p36WQoeG6Lruj3vjPG3IKiv1', 

    'DevOps Engineer | AWS Certified', 'DevOps Engineer', 'Toronto, Canada', 

    NULL, NULL, 'B.Eng, University of Toronto', TRUE, 

    5, '2025-12-30 12:00:00' -- Simulating a locked account for testing

);

