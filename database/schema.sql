-- FindIt - Smart Lost and Found Management System (D08)
-- [Asumsi desain] MySQL 8+. Sesuaikan dengan keputusan kelompok sebelum implementasi final.

CREATE DATABASE IF NOT EXISTS findit_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
USE findit_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('MEMBER', 'ADMIN') NOT NULL,
    phone_number VARCHAR(30),
    staff_code VARCHAR(30),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reporter_id BIGINT NOT NULL,
    report_type ENUM('LOST', 'FOUND') NOT NULL,
    item_name VARCHAR(120) NOT NULL,
    category VARCHAR(60) NOT NULL,
    description TEXT NOT NULL,
    location VARCHAR(150) NOT NULL,
    event_date DATE NOT NULL,
    image_path VARCHAR(255),
    status ENUM('OPEN', 'MATCHED', 'CLAIMED', 'RETURNED', 'CLOSED') NOT NULL DEFAULT 'OPEN',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_reports_user FOREIGN KEY (reporter_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS lost_report_details (
    report_id BIGINT PRIMARY KEY,
    last_seen_detail VARCHAR(255),
    CONSTRAINT fk_lost_report FOREIGN KEY (report_id) REFERENCES reports(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS found_report_details (
    report_id BIGINT PRIMARY KEY,
    storage_location VARCHAR(150),
    CONSTRAINT fk_found_report FOREIGN KEY (report_id) REFERENCES reports(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS claims (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    found_report_id BIGINT NOT NULL,
    claimant_id BIGINT NOT NULL,
    reviewer_id BIGINT,
    proof_description TEXT NOT NULL,
    status ENUM('PENDING', 'APPROVED', 'REJECTED') NOT NULL DEFAULT 'PENDING',
    review_note TEXT,
    claim_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    reviewed_at DATETIME,
    CONSTRAINT fk_claim_report FOREIGN KEY (found_report_id) REFERENCES reports(id),
    CONSTRAINT fk_claim_claimant FOREIGN KEY (claimant_id) REFERENCES users(id),
    CONSTRAINT fk_claim_reviewer FOREIGN KEY (reviewer_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS match_results (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    lost_report_id BIGINT NOT NULL,
    found_report_id BIGINT NOT NULL,
    score DOUBLE NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_match_lost FOREIGN KEY (lost_report_id) REFERENCES reports(id),
    CONSTRAINT fk_match_found FOREIGN KEY (found_report_id) REFERENCES reports(id)
);

CREATE TABLE IF NOT EXISTS notifications (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    type VARCHAR(50) NOT NULL,
    message VARCHAR(255) NOT NULL,
    is_read BOOLEAN NOT NULL DEFAULT FALSE,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_notification_user FOREIGN KEY (user_id) REFERENCES users(id)
);

-- Index dasar (opsional, untuk performa pencarian)
CREATE INDEX idx_reports_type_status ON reports(report_type, status);
CREATE INDEX idx_reports_category ON reports(category);
CREATE INDEX idx_reports_event_date ON reports(event_date);
CREATE INDEX idx_claims_status ON claims(status);
CREATE INDEX idx_notifications_user_read ON notifications(user_id, is_read);
