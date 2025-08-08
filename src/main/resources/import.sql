-- Insert test candidates (let Hibernate auto-generate IDs)
INSERT INTO candidates (firstName, lastName, email, phone, bio, yearsOfExperience) VALUES 
('John', 'Doe', 'john.doe@example.com', '+1-555-0101', 'Experienced full-stack developer with expertise in Java and React', 5),
('Jane', 'Smith', 'jane.smith@example.com', '+1-555-0102', 'Senior backend developer specializing in microservices architecture', 8),
('Mike', 'Johnson', 'mike.johnson@example.com', '+1-555-0103', 'Frontend specialist with strong UI/UX design skills', 3),
('Sarah', 'Williams', 'sarah.williams@example.com', '+1-555-0104', 'DevOps engineer with cloud infrastructure expertise', 6),
('David', 'Brown', 'david.brown@example.com', '+1-555-0105', 'Mobile app developer with cross-platform experience', 4);

-- Insert skills for candidates (using auto-generated IDs)
INSERT INTO candidate_skills (candidate_id, skill) VALUES 
-- John Doe skills (ID will be 1)
(1, 'Java'),
(1, 'Spring Boot'),
(1, 'React'),
(1, 'JavaScript'),
(1, 'PostgreSQL'),
(1, 'Docker'),

-- Jane Smith skills (ID will be 2)
(2, 'Java'),
(2, 'Spring Boot'),
(2, 'Microservices'),
(2, 'Kubernetes'),
(2, 'MongoDB'),
(2, 'REST APIs'),
(2, 'Apache Kafka'),

-- Mike Johnson skills (ID will be 3)
(3, 'JavaScript'),
(3, 'React'),
(3, 'Vue.js'),
(3, 'HTML5'),
(3, 'CSS3'),
(3, 'TypeScript'),
(3, 'Figma'),

-- Sarah Williams skills (ID will be 4)
(4, 'AWS'),
(4, 'Docker'),
(4, 'Kubernetes'),
(4, 'Terraform'),
(4, 'Jenkins'),
(4, 'Python'),
(4, 'Linux'),

-- David Brown skills (ID will be 5)
(5, 'React Native'),
(5, 'Flutter'),
(5, 'Swift'),
(5, 'Kotlin'),
(5, 'Firebase'),
(5, 'REST APIs');
