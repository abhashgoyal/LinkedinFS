CREATE DATABASE IF NOT EXISTS linkedin_recruitment_db;
USE linkedin_recruitment_db;

CREATE TABLE IF NOT EXISTS jobs (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   title VARCHAR(200) NOT NULL,
   company VARCHAR(100) NOT NULL,
   description TEXT NOT NULL,
   location VARCHAR(100) NOT NULL,
   category VARCHAR(50) NOT NULL,
   job_type ENUM('FULL_TIME', 'PART_TIME', 'CONTRACT', 'INTERNSHIP') NOT NULL,
   salary_range VARCHAR(100),
   requirements TEXT,
   posted_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   is_active BOOLEAN DEFAULT TRUE,
   INDEX idx_category (category),
   INDEX idx_location (location),
   INDEX idx_job_type (job_type),
   INDEX idx_is_active (is_active),
   INDEX idx_posted_at (posted_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS job_applications (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   job_id BIGINT NOT NULL,
   user_id BIGINT NOT NULL,
   resume_url VARCHAR(500),
   cover_letter TEXT,
   status ENUM('PENDING', 'REVIEWING', 'ACCEPTED', 'REJECTED', 'WITHDRAWN') NOT NULL DEFAULT 'PENDING',
   applied_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
   FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
   UNIQUE KEY unique_application (job_id, user_id),
   INDEX idx_user_id (user_id),
   INDEX idx_job_id (job_id),
   INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;





INSERT INTO jobs (title, company, description, location, category, job_type, salary_range, requirements, posted_at, is_active)

VALUES 

('Senior Java Developer', 'TechCorp', 'We are looking for a Spring Boot expert.', 'Remote', 'Engineering', 'FULL_TIME', '100k - 130k', 'Java, Spring Boot, MySQL', NOW(), TRUE),

('Frontend Intern', 'WebFlow', 'Learn React and Tailwind CSS.', 'New York', 'Design', 'INTERNSHIP', '25/hr', 'Basic HTML/CSS knowledge', NOW(), TRUE),

('Cloud Architect', 'SkyNet Solutions', 'Design scalable cloud infrastructure.', 'San Francisco', 'Infrastructure', 'CONTRACT', '90/hr', 'AWS/Azure certification', NOW(), TRUE),

('QA Engineer', 'BugSlayers', 'Manual and automated testing.', 'Remote', 'Engineering', 'PART_TIME', '40k - 50k', 'Selenium, JUnit', NOW(), TRUE),

('Project Manager', 'BuildIt Inc', 'Lead construction software projects.', 'Austin', 'Management', 'FULL_TIME', '110k', 'PMP Certification', NOW(), TRUE);



INSERT INTO job_applications (job_id, user_id, resume_url, cover_letter, status, applied_at, updated_at)

VALUES 

(1, 101, 'https://storage.com/resumes/user101.pdf', 'I am a perfect fit for this Java role.', 'PENDING', NOW(), NOW()),

(1, 102, 'https://storage.com/resumes/user102.pdf', 'Expert in Spring Boot with 5 years experience.', 'REVIEWING', NOW(), NOW()),

(2, 103, 'https://storage.com/resumes/user103.pdf', 'Excited to start my career in Frontend.', 'ACCEPTED', NOW(), NOW()),

(3, 101, 'https://storage.com/resumes/user101_v2.pdf', 'Applying for the Cloud Architect position.', 'REJECTED', NOW(), NOW()),

(5, 104, 'https://storage.com/resumes/user104.pdf', 'Seasoned PM with strong leadership skills.', 'WITHDRAWN', NOW(), NOW());

