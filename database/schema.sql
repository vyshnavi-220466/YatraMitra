-- YatraMitra MySQL 8 Schema for Andhra Pradesh Godavari Adi Pushkaralu 2027
CREATE DATABASE IF NOT EXISTS yatramitra_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE yatramitra_db;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'STAFF', 'VOLUNTEER') NOT NULL DEFAULT 'STAFF',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS ghats (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    location VARCHAR(255) NOT NULL,
    latitude DECIMAL(9,6) NOT NULL,
    longitude DECIMAL(9,6) NOT NULL,
    bathing_access_status VARCHAR(100) NOT NULL DEFAULT 'PENDING_OFFICIAL_CONFIRMATION_DEMO',
    crowd_level ENUM('LOW', 'MODERATE', 'HIGH') NOT NULL DEFAULT 'LOW',
    estimated_wait_minutes INT DEFAULT 5,
    medical_camp_info VARCHAR(255),
    accessibility_info VARCHAR(500),
    facilities_csv VARCHAR(500),
    is_demo_data BOOLEAN NOT NULL DEFAULT TRUE,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS facilities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(160) NOT NULL,
    category VARCHAR(80) NOT NULL,
    location VARCHAR(255),
    latitude DECIMAL(9,6),
    longitude DECIMAL(9,6),
    operating_hours VARCHAR(100),
    status ENUM('ACTIVE', 'MAINTENANCE') DEFAULT 'ACTIVE',
    accessible BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS transport_locations (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(160) NOT NULL,
    transport_type ENUM('RAILWAY', 'BUS', 'PARKING', 'SHUTTLE', 'AIRPORT') NOT NULL,
    address VARCHAR(255),
    latitude DECIMAL(9,6),
    longitude DECIMAL(9,6)
);

CREATE TABLE IF NOT EXISTS crowd_updates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ghat_id BIGINT NOT NULL,
    crowd_level ENUM('LOW', 'MODERATE', 'HIGH') NOT NULL,
    estimated_wait_minutes INT DEFAULT 0,
    updated_by VARCHAR(160),
    is_demo_data BOOLEAN NOT NULL DEFAULT TRUE,
    recorded_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (ghat_id) REFERENCES ghats(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS emergency_requests (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    reporter_name VARCHAR(120) NOT NULL,
    contact_phone VARCHAR(25) NOT NULL,
    emergency_type VARCHAR(60) NOT NULL,
    location VARCHAR(200) NOT NULL,
    details TEXT NOT NULL,
    status ENUM('OPEN', 'IN_PROGRESS', 'RESOLVED') DEFAULT 'OPEN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS lost_and_found_reports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    category ENUM('LOST_PERSON', 'LOST_BELONGINGS', 'FOUND_ITEM') NOT NULL,
    last_seen_location VARCHAR(200) NOT NULL,
    reporter_name VARCHAR(120) NOT NULL,
    contact_phone VARCHAR(25) NOT NULL,
    description TEXT NOT NULL,
    status ENUM('REPORTED', 'SEARCHING', 'RESOLVED') DEFAULT 'REPORTED',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS faqs (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    language_code VARCHAR(10) NOT NULL DEFAULT 'en',
    question VARCHAR(500) NOT NULL,
    answer TEXT NOT NULL,
    is_verified BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS festival_info (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    primary_location VARCHAR(150) NOT NULL,
    official_reference VARCHAR(255),
    description TEXT
);

CREATE TABLE IF NOT EXISTS staff_members (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    registration_id VARCHAR(40) NOT NULL UNIQUE,
    full_name VARCHAR(120) NOT NULL,
    phone VARCHAR(20) NOT NULL UNIQUE,
    staff_role VARCHAR(60) NOT NULL,
    pin_hash VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
