-- Run once in MySQL Workbench to create the booking table in an existing database.
USE apartment_society;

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

SHOW COLUMNS FROM amenity_bookings;
