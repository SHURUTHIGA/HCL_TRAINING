-- Run this file in MySQL Workbench to create and inspect the project database.
CREATE DATABASE IF NOT EXISTS apartment_society
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE apartment_society;

-- Amenity table used by the implemented amenity REST API.
CREATE TABLE IF NOT EXISTS amenities (
    id BIGINT NOT NULL AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    location VARCHAR(150) NOT NULL,
    opening_time TIME NOT NULL,
    closing_time TIME NOT NULL,
    capacity INT NOT NULL,
    booking_required BOOLEAN NOT NULL,
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_amenities_name UNIQUE (name)
);

-- Apartment unit table.
CREATE TABLE IF NOT EXISTS flats (
    id BIGINT NOT NULL AUTO_INCREMENT,
    flat_number VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_flats_flat_number UNIQUE (flat_number)
);

-- Residents belong to an apartment unit.
CREATE TABLE IF NOT EXISTS residents (
    id BIGINT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(30),
    flat_id BIGINT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_residents_email UNIQUE (email),
    CONSTRAINT fk_residents_flat FOREIGN KEY (flat_id) REFERENCES flats (id)
);

-- Amenity bookings reserve a time interval for one resident.
CREATE TABLE IF NOT EXISTS amenity_bookings (
    id BIGINT NOT NULL AUTO_INCREMENT,
    resident_id BIGINT NOT NULL,
    amenity_id BIGINT NOT NULL,
    booking_date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    remarks VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_bookings_resident FOREIGN KEY (resident_id) REFERENCES residents (id),
    CONSTRAINT fk_bookings_amenity FOREIGN KEY (amenity_id) REFERENCES amenities (id),
    INDEX idx_bookings_amenity_date_status (amenity_id, booking_date, status)
);

-- Visitor records link a visitor to the resident and flat they are visiting.
CREATE TABLE IF NOT EXISTS visitors (
    id BIGINT NOT NULL AUTO_INCREMENT,
    visitor_name VARCHAR(150) NOT NULL,
    phone_number VARCHAR(20) NOT NULL,
    purpose VARCHAR(255) NOT NULL,
    resident_id BIGINT NOT NULL,
    flat_id BIGINT NOT NULL,
    visit_date DATE NOT NULL,
    check_in_time TIME,
    check_out_time TIME,
    status VARCHAR(20) NOT NULL DEFAULT 'EXPECTED',
    remarks VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_visitors_resident FOREIGN KEY (resident_id) REFERENCES residents (id),
    CONSTRAINT fk_visitors_flat FOREIGN KEY (flat_id) REFERENCES flats (id),
    INDEX idx_visitors_visit_date_status (visit_date, status)
);

-- Society expenses record categorized costs and their payment state.
CREATE TABLE IF NOT EXISTS expenses (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(1000),
    category VARCHAR(40) NOT NULL,
    amount DECIMAL(12, 2) NOT NULL,
    expense_date DATE NOT NULL,
    payment_method VARCHAR(30) NOT NULL,
    paid_to VARCHAR(150) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    remarks VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_expenses_title_amount_date UNIQUE (title, amount, expense_date)
);

-- Complaint records associate resident reports with the affected apartment unit.
CREATE TABLE IF NOT EXISTS complaints (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(2000) NOT NULL,
    resident_id BIGINT NOT NULL,
    flat_id BIGINT NOT NULL,
    category VARCHAR(40) NOT NULL,
    priority VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'OPEN',
    created_date DATE NOT NULL,
    resolved_date DATE,
    remarks VARCHAR(1000),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT fk_complaints_resident FOREIGN KEY (resident_id) REFERENCES residents (id),
    CONSTRAINT fk_complaints_flat FOREIGN KEY (flat_id) REFERENCES flats (id),
    INDEX idx_complaints_resident_status (resident_id, status),
    INDEX idx_complaints_flat_status (flat_id, status)
);

-- Notices communicate dated updates to residents.
CREATE TABLE IF NOT EXISTS notices (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(2000) NOT NULL,
    notice_type VARCHAR(30) NOT NULL,
    publish_date DATE NOT NULL,
    expiry_date DATE,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    INDEX idx_notices_active_publish_expiry (active, publish_date, expiry_date)
);

-- Bills associate monthly charges and payments with residents and flats.
CREATE TABLE IF NOT EXISTS bills (
    id BIGINT NOT NULL AUTO_INCREMENT,
    bill_number VARCHAR(45) NOT NULL,
    resident_id BIGINT NOT NULL,
    flat_id BIGINT NOT NULL,
    bill_type VARCHAR(30) NOT NULL,
    billing_month TINYINT NOT NULL,
    billing_year SMALLINT NOT NULL,
    amount DECIMAL(12, 2) NOT NULL,
    due_date DATE NOT NULL,
    payment_date DATE,
    payment_status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    payment_method VARCHAR(30),
    remarks VARCHAR(1000),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    CONSTRAINT uk_bills_bill_number UNIQUE (bill_number),
    CONSTRAINT uk_bills_flat_period UNIQUE (flat_id, bill_type, billing_month, billing_year),
    CONSTRAINT fk_bills_resident FOREIGN KEY (resident_id) REFERENCES residents (id),
    CONSTRAINT fk_bills_flat FOREIGN KEY (flat_id) REFERENCES flats (id),
    INDEX idx_bills_resident_created (resident_id, created_at),
    INDEX idx_bills_flat_created (flat_id, created_at),
    INDEX idx_bills_status_due_date (payment_status, due_date)
);

-- Add one example amenity if it is not already present.
INSERT INTO amenities (
    name, description, location, opening_time, closing_time, capacity, booking_required, is_active
)
SELECT 'Community Gym', 'Fitness room for residents', 'Ground floor', '06:00:00', '22:00:00', 20, TRUE, TRUE
WHERE NOT EXISTS (
    SELECT 1
    FROM amenities
    WHERE name = 'Community Gym'
);

-- Display the created tables and example row.
SHOW TABLES;
SELECT id, name, description, location, opening_time, closing_time, capacity,
       booking_required, is_active, created_at, updated_at
FROM amenities;
