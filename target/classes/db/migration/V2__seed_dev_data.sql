-- Seed Skills
INSERT INTO skills (id, name) VALUES (1, 'Java');
INSERT INTO skills (id, name) VALUES (2, 'Spring Boot');
INSERT INTO skills (id, name) VALUES (3, 'React');
INSERT INTO skills (id, name) VALUES (4, 'Python');
INSERT INTO skills (id, name) VALUES (5, 'Embedded C');
INSERT INTO skills (id, name) VALUES (6, 'PCB Design');
INSERT INTO skills (id, name) VALUES (7, 'PyTorch');
INSERT INTO skills (id, name) VALUES (8, 'Computer Vision');
INSERT INTO skills (id, name) VALUES (9, 'Edge AI');
INSERT INTO skills (id, name) VALUES (10, 'ROS2');
INSERT INTO skills (id, name) VALUES (11, 'TypeScript');
INSERT INTO skills (id, name) VALUES (12, 'FastAPI');

-- Seed Users
-- Password is 'password' for all seed users
INSERT INTO users (id, name, email, password, mobile, student_id, institution, university, department, course, year, state, city, verified_student, avatar, innovation_score, role, status) VALUES
('usr-std-001', 'Aarav Sharma', 'aarav.sharma@nitk.edu.in', '$2a$10$831m70rV6bTzV4fE.v34eOHrNl02m5a8hFm3eD/dYk6F1BfUe.hK6', '+91 98765 43210', '2023CSB1042', 'National Institute of Technology Karnataka (NITK)', 'NITK Surathkal', 'Artificial Intelligence & Machine Learning', 'B.Tech in AI & Data Engineering', '3rd Year (Class of 2027)', 'Karnataka', 'Surathkal', TRUE, 'https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=150', 840, 'STUDENT', 'active'),
('usr-std-002', 'Pooja Iyer', 'pooja.iyer@ceg.annauniv.edu', '$2a$10$831m70rV6bTzV4fE.v34eOHrNl02m5a8hFm3eD/dYk6F1BfUe.hK6', '+91 98451 12345', '2023ECE088', 'College of Engineering, Guindy', 'Anna University', 'Electronics & Communication Engineering', 'B.E. Electronics & Communication', '3rd Year', 'Tamil Nadu', 'Chennai', TRUE, 'https://images.unsplash.com/photo-1573496359142-b8d87734a5a2?w=150', 790, 'STUDENT', 'active'),
('usr-std-003', 'Vikramaditya Deshmukh', 'vikram.d@vjti.ac.in', '$2a$10$831m70rV6bTzV4fE.v34eOHrNl02m5a8hFm3eD/dYk6F1BfUe.hK6', '+91 98200 67890', '2023MECH014', 'Veermata Jijabai Technological Institute (VJTI)', 'VJTI Mumbai', 'Mechanical Engineering', 'B.Tech Mechanical', '3rd Year', 'Maharashtra', 'Mumbai', TRUE, 'https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=150', 780, 'STUDENT', 'active'),
('usr-std-004', 'Ananya Sen', 'ananya.sen@nid.edu', '$2a$10$831m70rV6bTzV4fE.v34eOHrNl02m5a8hFm3eD/dYk6F1BfUe.hK6', '+91 99112 33445', '2023DES042', 'National Institute of Design', 'NID Ahmedabad', 'Interaction Design', 'B.Des Interaction Design', '3rd Year', 'Gujarat', 'Ahmedabad', TRUE, 'https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=150', 760, 'STUDENT', 'active'),
('usr-std-005', 'Rahul Verma', 'rahul.verma@kec.ac.in', '$2a$10$831m70rV6bTzV4fE.v34eOHrNl02m5a8hFm3eD/dYk6F1BfUe.hK6', '+91 94411 55667', '2023KEC045', 'Kuppam Engineering College', 'KEC Kuppam', 'Computer Science & Engineering', 'B.Tech CSE', '3rd Year', 'Andhra Pradesh', 'Kuppam', TRUE, 'https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=150', 720, 'STUDENT', 'active');

-- Seed User-Skills Mapping
INSERT INTO user_skills (user_id, skill_id) VALUES
('usr-std-001', 7), ('usr-std-001', 8), ('usr-std-001', 9), ('usr-std-001', 10), ('usr-std-001', 11), ('usr-std-001', 12),
('usr-std-002', 5), ('usr-std-002', 6),
('usr-std-003', 10),
('usr-std-004', 11),
('usr-std-005', 1), ('usr-std-005', 2), ('usr-std-005', 3);

-- Seed Profiles
INSERT INTO profiles (user_id, bio, github, linkedin, twitter, leetcode, instagram, portfolio, experience) VALUES
('usr-std-001', 'AI/ML undergraduate researching edge computer vision for precision agriculture & autonomous micro-drones.', 'https://github.com/aarav-ai', 'https://linkedin.com/in/aarav-sharma-ai', 'https://x.com/aarav_ai_dev', 'https://leetcode.com/aarav_codes', 'https://instagram.com/aarav_sharma_tech', 'https://aarav.ai', '1 Year Research Intern'),
('usr-std-002', 'Hardware developer designing ultra low-power IoT telemetry boards.', 'https://github.com/pooja-embedded', 'https://linkedin.com/in/pooja-iyer-hardware', NULL, 'https://leetcode.com/pooja_circuits', NULL, NULL, '6 Months IoT Intern'),
('usr-std-003', 'Robotics enthusiast focused on mechanical design and drone aerodynamics.', 'https://github.com/vikram-d', 'https://linkedin.com/in/vikram-deshmukh', NULL, NULL, NULL, NULL, 'Freelance CAD Designer'),
('usr-std-004', 'UX designer designing interfaces for farmers and low-literacy users.', 'https://github.com/ananya-design', 'https://linkedin.com/in/ananya-sen', NULL, NULL, NULL, NULL, 'Design Intern'),
('usr-std-005', 'Full-stack developer building enterprise web applications.', 'https://github.com/rahul-verma', 'https://linkedin.com/in/rahul-verma', NULL, 'https://leetcode.com/rahul_codes', NULL, NULL, 'Junior Java Dev');

-- Seed Profile Interests
INSERT INTO profile_interests (profile_id, interest) VALUES
('usr-std-001', 'Precision Agriculture'), ('usr-std-001', 'Edge Computing'),
('usr-std-002', 'Edge IoT'), ('usr-std-002', 'Bio-Sensors'),
('usr-std-003', 'Drone Aerodynamics'),
('usr-std-004', 'Usability Testing'),
('usr-std-005', 'Spring Boot Microservices');

-- Seed Events
INSERT INTO events (id, code, title, organizer, event_type, max_team_size, min_team_size, description, venue, state, city, mode, status, deadline, start_date, end_date, registration_open_date, registration_close_date) VALUES
('ev-001', 'SIH-2026-NAT', 'Smart India Hackathon 2026 (SIH)', 'Ministry of Education Innovation Cell & AICTE', 'Government Challenge', 6, 6, 'The premier national innovation challenge for Indian engineering colleges.', 'IISc Nodal Innovation Center, Bengaluru', 'Karnataka', 'Bengaluru', 'Hybrid', 'PUBLISHED', 'March 31, 2026', '2026-04-18 08:00:00', '2026-04-20 18:00:00', '2026-01-15 00:00:00', '2026-03-31 23:59:59'),
('ev-kec-001', 'KEC-AI26-HACK', 'KEC National AI & Smart Robotics Hackathon 2026', 'Kuppam Engineering College', 'Hackathon', 6, 3, 'Annual national flagship hackathon hosted by Kuppam Engineering College.', 'KEC Central Auditorium, Kuppam', 'Andhra Pradesh', 'Kuppam', 'Offline', 'PUBLISHED', 'April 30, 2026', '2026-05-10 09:00:00', '2026-05-12 17:00:00', '2026-02-01 00:00:00', '2026-04-30 23:59:59');

-- Seed Teams
INSERT INTO teams (id, name, project_id, project_name, domain, leader_id, max_members, status, created_at, event_id) VALUES
('team-001', 'Team AgriVision AI', 'proj-001', 'AgriVision AI — Edge Micro-Drone for Autonomous Orchard Spraying', 'Agritech & Autonomous UAVs', 'usr-std-001', 6, 'forming', '2025-09-01 10:00:00', 'ev-001');

-- Seed Team Required Roles
INSERT INTO team_required_roles (team_id, role, department_hint, filled, filled_by) VALUES
('team-001', 'AI & Vision Lead', 'CSE / AIML', TRUE, 'Aarav Sharma'),
('team-001', 'Hardware & Telemetry', 'ECE', TRUE, 'Pooja Iyer'),
('team-001', 'Airframe & Robotics', 'Mechanical', TRUE, 'Vikramaditya Deshmukh'),
('team-001', 'Farmer UX & Usability', 'Design / UI', TRUE, 'Ananya Sen'),
('team-001', 'Cloud Backend Specialist', 'CSE / IT', FALSE, NULL),
('team-001', 'Safety & Field Compliance Lead', 'Management', FALSE, NULL);

-- Seed Team Members
INSERT INTO team_members (team_id, user_id, role, joined_at) VALUES
('team-001', 'usr-std-001', 'AI & Vision Lead', '2025-09-01 10:00:00'),
('team-001', 'usr-std-002', 'Hardware & Telemetry', '2025-09-01 10:05:00'),
('team-001', 'usr-std-003', 'Airframe & Robotics', '2025-09-01 10:10:00'),
('team-001', 'usr-std-004', 'Farmer UX & Usability', '2025-09-01 10:15:00');

-- Reset sequences for serial keys
SELECT setval('skills_id_seq', (SELECT MAX(id) FROM skills));
