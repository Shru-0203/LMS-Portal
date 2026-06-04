-- =============================================
-- Student Portal v3 - Complete Database Setup
-- Run this in MySQL 8.0 Command Line Client
-- =============================================

CREATE DATABASE IF NOT EXISTS studentportal;
USE studentportal;

DROP TABLE IF EXISTS social_media;
DROP TABLE IF EXISTS placement_applications;
DROP TABLE IF EXISTS placement_status;
DROP TABLE IF EXISTS training;
DROP TABLE IF EXISTS achievements;
DROP TABLE IF EXISTS teacher_achievements;
DROP TABLE IF EXISTS certificates;
DROP TABLE IF EXISTS leaves;
DROP TABLE IF EXISTS attendance;
DROP TABLE IF EXISTS marks;
DROP TABLE IF EXISTS fees;
DROP TABLE IF EXISTS student;
DROP TABLE IF EXISTS teacher;
DROP TABLE IF EXISTS admin_users;

-- ADMIN
CREATE TABLE admin_users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    full_name VARCHAR(100),
    email VARCHAR(100)
);
INSERT INTO admin_users VALUES (1,'admin','admin@123','System Administrator','admin@portal.com');

-- TEACHER TABLE
CREATE TABLE teacher (
    teacher_id   VARCHAR(20) PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    dob          DATE,
    gender       VARCHAR(10),
    email        VARCHAR(100),
    phone        VARCHAR(15),
    address      TEXT,
    education    VARCHAR(100),
    subject      VARCHAR(100),
    experience   VARCHAR(50),
    joining_date DATE,
    salary       DECIMAL(10,2),
    password     VARCHAR(50) NOT NULL
);
INSERT INTO teacher VALUES
('T001','Dr. Anita Sharma','1985-04-10','Female','anita.sharma@portal.com','9988776655','12 College Road, Delhi','Ph.D Computer Science','Data Structures & Algorithms','12 years','2012-07-01',95000,'teach@123'),
('T002','Prof. Ravi Mehta','1980-09-22','Male','ravi.mehta@portal.com','9988776644','45 University Ave, Mumbai','M.Tech Information Technology','Cloud Computing & Networks','18 years','2006-06-15',110000,'teach@123'),
('T003','Ms. Prerna Joshi','1990-01-15','Female','prerna.joshi@portal.com','9988776633','8 Faculty Lane, Pune','M.Sc Mathematics','Engineering Mathematics','8 years','2016-07-01',75000,'teach@123');

-- STUDENT TABLE (with teacher_id foreign key for assignment)
CREATE TABLE student (
    rollno         VARCHAR(20) PRIMARY KEY,
    name           VARCHAR(100) NOT NULL,
    fname          VARCHAR(100),
    mname          VARCHAR(100),
    dob            DATE,
    email          VARCHAR(100),
    phone          VARCHAR(15),
    address        TEXT,
    course         VARCHAR(50),
    branch         VARCHAR(50),
    semester       VARCHAR(20),
    admission_year VARCHAR(10),
    password       VARCHAR(50) NOT NULL,
    cgpa           DECIMAL(3,2) DEFAULT 0.00,
    teacher_id     VARCHAR(20),
    attendance     VARCHAR(10),
    FOREIGN KEY (teacher_id) REFERENCES teacher(teacher_id) ON DELETE SET NULL
);
INSERT INTO student VALUES
('1001','John Doe','Richard Doe','Mary Doe','2002-05-15','john.doe@portal.com','9876543210','123 Main Street, New York','B.Tech','Computer Science','Semester 6','2021','stud@123',8.50,'T001','92%'),
('1002','Jane Smith','Robert Smith','Sarah Smith','2003-03-20','jane.smith@portal.com','9876543211','456 Oak Avenue, Boston','B.Tech','Computer Science','Semester 6','2021','stud@123',9.10,'T001','88%'),
('1003','Rahul Kumar','Vijay Kumar','Sunita Kumar','2002-07-10','rahul.kumar@portal.com','9876543212','789 Park Road, Mumbai','B.Tech','Information Technology','Semester 4','2022','stud@123',7.80,'T002','78%'),
('1004','Priya Sharma','Rajesh Sharma','Neeta Sharma','2003-11-25','priya.sharma@portal.com','9876543213','321 Lake View, Bangalore','B.Tech','Electronics','Semester 6','2021','stud@123',8.20,'T002','85%'),
('1005','Amit Patel','Suresh Patel','Kavita Patel','2002-09-18','amit.patel@portal.com','9876543214','555 Garden Street, Ahmedabad','B.Tech','Mechanical Engineering','Semester 6','2021','stud@123',7.50,'T003','74%');

-- MARKS TABLE (semester-wise, teacher-linked)
CREATE TABLE marks (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    student_id   VARCHAR(20) NOT NULL,
    teacher_id   VARCHAR(20) NOT NULL,
    subject      VARCHAR(100) NOT NULL,
    semester     VARCHAR(20) NOT NULL,
    marks        INT DEFAULT 0 CHECK (marks >= 0 AND marks <= 100),
    entered_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uq_marks (student_id, teacher_id, subject, semester),
    FOREIGN KEY (student_id) REFERENCES student(rollno) ON DELETE CASCADE,
    FOREIGN KEY (teacher_id) REFERENCES teacher(teacher_id) ON DELETE CASCADE
);

-- Sample marks data (teacher T001 enters for students 1001, 1002)
INSERT INTO marks (student_id, teacher_id, subject, semester, marks) VALUES
('1001','T001','Data Structures','Sem 6',85),
('1001','T001','DBMS','Sem 6',78),
('1001','T001','Operating Systems','Sem 6',90),
('1002','T001','Data Structures','Sem 6',92),
('1002','T001','DBMS','Sem 6',88),
('1002','T001','Operating Systems','Sem 6',95),
('1001','T001','Data Structures','Sem 5',80),
('1001','T001','DBMS','Sem 5',75),
('1002','T001','Data Structures','Sem 5',88),
('1002','T001','DBMS','Sem 5',82),
('1003','T002','Computer Networks','Sem 4',72),
('1003','T002','Cloud Computing','Sem 4',68),
('1004','T002','Computer Networks','Sem 6',77),
('1004','T002','Cloud Computing','Sem 6',81),
('1005','T003','Engineering Mathematics','Sem 6',65),
('1005','T003','Engineering Mathematics','Sem 5',70);

-- SUPPORTING TABLES
CREATE TABLE fees (id INT AUTO_INCREMENT PRIMARY KEY, rollno VARCHAR(20), semester VARCHAR(20), fee_type VARCHAR(50), amount DECIMAL(10,2), status VARCHAR(20) DEFAULT 'Pending', payment_date DATE, transaction_id VARCHAR(50), FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE attendance (id INT AUTO_INCREMENT PRIMARY KEY, rollno VARCHAR(20), subject_code VARCHAR(20), subject_name VARCHAR(100), total_classes INT DEFAULT 0, attended INT DEFAULT 0, FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE leaves (id INT AUTO_INCREMENT PRIMARY KEY, rollno VARCHAR(20), leave_type VARCHAR(50), from_date DATE, to_date DATE, reason TEXT, status VARCHAR(20) DEFAULT 'Pending', applied_date DATE, FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE achievements (id INT AUTO_INCREMENT PRIMARY KEY, rollno VARCHAR(20), achievement_type VARCHAR(50), title VARCHAR(200), description TEXT, achievement_date DATE, has_certificate VARCHAR(10) DEFAULT 'No', document_path VARCHAR(500) DEFAULT '', FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE training (id INT AUTO_INCREMENT PRIMARY KEY, rollno VARCHAR(20), type VARCHAR(20), company VARCHAR(100), role VARCHAR(100), duration VARCHAR(50), start_date DATE, end_date DATE, status VARCHAR(20), has_certificate VARCHAR(10) DEFAULT 'No', FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE placement_status (rollno VARCHAR(20) PRIMARY KEY, is_placed VARCHAR(10) DEFAULT 'No', company VARCHAR(100), package VARCHAR(20), placement_date DATE, FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE placement_applications (id INT AUTO_INCREMENT PRIMARY KEY, rollno VARCHAR(20), company VARCHAR(100), role VARCHAR(100), applied_date DATE, status VARCHAR(20), interview_date DATE, package VARCHAR(20), remarks TEXT, FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);
CREATE TABLE social_media (rollno VARCHAR(20) PRIMARY KEY, linkedin VARCHAR(200), github VARCHAR(200), hackerrank VARCHAR(200), codechef VARCHAR(200), leetcode VARCHAR(200), portfolio VARCHAR(200), FOREIGN KEY (rollno) REFERENCES student(rollno) ON DELETE CASCADE);

CREATE TABLE certificates (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    owner_id     VARCHAR(20) NOT NULL,
    owner_type   VARCHAR(10) NOT NULL,
    title        VARCHAR(200) NOT NULL,
    issuing_org  VARCHAR(200),
    description  TEXT,
    issue_date   DATE,
    document_path VARCHAR(500) DEFAULT '',
    created_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE teacher_achievements (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    teacher_id       VARCHAR(20) NOT NULL,
    achievement_type VARCHAR(50),
    title            VARCHAR(200) NOT NULL,
    description      TEXT,
    achievement_date DATE,
    document_path    VARCHAR(500) DEFAULT '',
    created_at       TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (teacher_id) REFERENCES teacher(teacher_id) ON DELETE CASCADE
);

-- Sample data
INSERT INTO fees VALUES (NULL,'1001','Semester 5','Tuition Fee',50000,'Paid','2023-08-15','TXN1001001'),(NULL,'1001','Semester 6','Tuition Fee',50000,'Pending',NULL,NULL),(NULL,'1002','Semester 5','Tuition Fee',50000,'Paid','2023-08-16','TXN1002001'),(NULL,'1002','Semester 6','Tuition Fee',50000,'Paid','2024-01-10','TXN1002002');
INSERT INTO attendance VALUES (NULL,'1001','CS601','Machine Learning',45,42),(NULL,'1001','CS602','Web Development',40,38),(NULL,'1002','CS601','Machine Learning',45,44),(NULL,'1002','CS602','Web Development',40,40);
INSERT INTO achievements VALUES (NULL,'1001','Competition','National Coding Championship','Secured 2nd position','2023-03-15','Yes',''),(NULL,'1002','Competition','Hackathon Winner','1st place in college hackathon','2023-09-10','Yes','');
INSERT INTO training VALUES (NULL,'1001','Internship','Tech Corp','Software Developer Intern','3 months','2023-06-01','2023-08-31','Completed','Yes');
INSERT INTO placement_status VALUES ('1002','Yes','Microsoft','22 LPA','2024-02-01');
INSERT INTO social_media VALUES ('1001','https://linkedin.com/in/johndoe','https://github.com/johndoe','','','https://leetcode.com/johndoe',''),('1002','https://linkedin.com/in/janesmith','https://github.com/janesmith','','','','');
INSERT INTO teacher_achievements (teacher_id, achievement_type, title, description, achievement_date) VALUES ('T001','Research','Best Research Paper Award','Awarded at National CS Conference 2023','2023-11-15'),('T002','Training','AWS Cloud Practitioner','Completed AWS Practitioner certification','2023-06-20');
INSERT INTO certificates (owner_id, owner_type, title, issuing_org, description, issue_date) VALUES ('T001','teacher','Oracle Certified Java Professional','Oracle Corporation','Java SE 11 Professional Certification','2022-05-10'),('1001','student','NPTEL Python Programming','IIT Madras','8-week online course certification','2023-09-30');

SELECT 'Database v3 setup complete!' AS Result;
