INSERT INTO patient_tbl (name, birth_date, email, gender) VALUES
('John Doe','1990-05-12','john.doe@gmail.com','Male'),
('Emma Watson','1995-03-22','emma.watson@gmail.com','Female'),
('Michael Brown','1988-11-05','michael.brown@gmail.com','Male');

INSERT INTO doctor (name, specialization, email) VALUES
('Dr. Rajesh Sharma', 'Cardiologist', 'rajesh.sharma@gmail.com'),
('Dr. Priya Verma', 'Dermatologist', 'priya.verma@gmail.com'),
('Dr. Amit Patel', 'Orthopedic', 'amit.patel@gmail.com'),
('Dr. Sneha Reddy', 'Neurologist', 'sneha.reddy@gmail.com'),
('Dr. Arjun Mehta', 'Pediatrician', 'arjun.mehta@gmail.com');

INSERT INTO appointment (appointment_time, reason, patient_id, doctor_id) VALUES
('2026-03-18 10:00:00', 'General Checkup', 1, 1),
('2026-03-18 11:30:00', 'Fever and Cold', 2, 1),
('2026-03-19 09:15:00', 'Routine Blood Test', 3, 2);