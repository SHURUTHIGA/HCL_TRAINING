-- Run once in MySQL Workbench to create the complaints table in an existing database.
USE apartment_society;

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

SHOW COLUMNS FROM complaints;
