USE apartment_society;
SHOW COLUMNS FROM amenities;-- Run once in MySQL Workbench if apartment_society.amenities was created before
USE apartment_society;

ALTER TABLE amenities
    ADD COLUMN opening_time TIME NOT NULL DEFAULT '06:00:00' AFTER location,
    ADD COLUMN closing_time TIME NOT NULL DEFAULT '22:00:00' AFTER opening_time,
    ADD COLUMN booking_required BOOLEAN NOT NULL DEFAULT TRUE AFTER capacity;

SHOW COLUMNS FROM amenities;
SELECT id, name, opening_time, closing_time, capacity, booking_required, is_active
FROM amenities;
