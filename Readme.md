DDL for student:

CREATE TABLE students (
id SERIAL PRIMARY KEY,
first_name VARCHAR(50) NOT NULL,
last_name VARCHAR(50) NOT NULL,
email VARCHAR(100) UNIQUE NOT NULL,
phone VARCHAR(20),
date_of_birth DATE,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


DML for student:
INSERT INTO students (first_name, last_name, email, phone, date_of_birth)
VALUES
('James',   'Anderson', 'james.anderson@email.com', '+1-555-101-2030', '2001-03-15'),
('Sophia',  'Martinez', 'sophia.martinez@email.com', '+1-555-202-3141', '2000-07-22'),
('Liam',    'Thompson', 'liam.thompson@email.com',  '+1-555-303-4252', '2002-11-08'),
('Olivia',  'Johnson',  'olivia.johnson@email.com', '+1-555-404-5363', '2001-05-30'),
('Noah',    'Williams', 'noah.williams@email.com',  '+1-555-505-6474', '2003-01-17'),
('Emma',    'Davis',    'emma.davis@email.com',     '+1-555-606-7585', '2000-09-04');
