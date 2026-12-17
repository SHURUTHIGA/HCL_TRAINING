-- Run once in MySQL Workbench to create the billing table in an existing database.
USE apartment_society;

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

SHOW COLUMNS FROM bills;
