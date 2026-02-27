CREATE DATABASE IF NOT EXISTS questionnaire_db DEFAULT CHARACTER SET utf8mb4;
USE questionnaire_db;

CREATE TABLE IF NOT EXISTS company (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(128) NOT NULL
);

CREATE TABLE IF NOT EXISTS questionnaire_submission (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    respondent_name VARCHAR(64) NOT NULL,
    company_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL,
    CONSTRAINT fk_submission_company FOREIGN KEY (company_id) REFERENCES company(id)
);

INSERT INTO company (name) VALUES
('OpenAI'),
('腾讯'),
('阿里巴巴'),
('字节跳动');
