-- Run once in MySQL Workbench to create the visitor table in an existing database.
USE apartment_society;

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

SHOW COLUMNS FROM visitors;
