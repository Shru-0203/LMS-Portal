-- =====================================================================
-- FIX SCRIPT - Run on your EXISTING database if you already have data
-- Fixes "No Students Found" by adding teacher_id mapping
-- Run: mysql -u root -p studentportal < fix_existing_database.sql
-- OR:  paste into MySQL Workbench and Execute
-- =====================================================================

USE studentportal;

-- ── Step 1: Add teacher_id column to student table (safe - skips if exists) ──
ALTER TABLE student ADD COLUMN IF NOT EXISTS teacher_id  VARCHAR(20) DEFAULT NULL;
ALTER TABLE student ADD COLUMN IF NOT EXISTS attendance  VARCHAR(10) DEFAULT NULL;

-- Add foreign key constraint (ignore duplicate error if already added)
ALTER IGNORE TABLE student ADD CONSTRAINT fk_student_teacher
    FOREIGN KEY (teacher_id) REFERENCES teacher(teacher_id) ON DELETE SET NULL;

-- ── Step 2: Assign YOUR existing students to teachers ─────────────────────
-- Edit these to match your actual roll numbers and teacher IDs!
--   T001 = Dr. Anita Sharma   →  students 1001, 1002
--   T002 = Prof. Ravi Mehta   →  students 1003, 1004
--   T003 = Ms. Prerna Joshi   →  student  1005
UPDATE student SET teacher_id='T001', attendance='92%' WHERE rollno='1001';
UPDATE student SET teacher_id='T001', attendance='88%' WHERE rollno='1002';
UPDATE student SET teacher_id='T002', attendance='78%' WHERE rollno='1003';
UPDATE student SET teacher_id='T002', attendance='85%' WHERE rollno='1004';
UPDATE student SET teacher_id='T003', attendance='74%' WHERE rollno='1005';

-- ── Step 3: Rebuild marks table with correct schema ───────────────────────
-- Backup old data first
CREATE TABLE IF NOT EXISTS marks_backup AS SELECT * FROM marks;

-- Drop and recreate with UNIQUE key (required for ON DUPLICATE KEY UPDATE)
DROP TABLE IF EXISTS marks;
CREATE TABLE marks (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    student_id   VARCHAR(20) NOT NULL,
    teacher_id   VARCHAR(20) NOT NULL,
    subject      VARCHAR(100) NOT NULL,
    semester     VARCHAR(20) NOT NULL,
    marks        INT DEFAULT 0,
    entered_at   TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    -- UNIQUE key is REQUIRED for INSERT ... ON DUPLICATE KEY UPDATE to work
    UNIQUE KEY uq_marks (student_id, teacher_id, subject, semester),
    FOREIGN KEY (student_id) REFERENCES student(rollno) ON DELETE CASCADE,
    FOREIGN KEY (teacher_id) REFERENCES teacher(teacher_id) ON DELETE CASCADE
);

-- ── Step 4: Insert sample marks so student portal shows something ─────────
INSERT IGNORE INTO marks (student_id, teacher_id, subject, semester, marks) VALUES
('1001','T001','Data Structures & Algorithms','Sem 6',85),
('1001','T001','Data Structures & Algorithms','Sem 5',80),
('1002','T001','Data Structures & Algorithms','Sem 6',92),
('1002','T001','Data Structures & Algorithms','Sem 5',88),
('1003','T002','Cloud Computing & Networks',  'Sem 4',72),
('1003','T002','Cloud Computing & Networks',  'Sem 3',68),
('1004','T002','Cloud Computing & Networks',  'Sem 6',77),
('1005','T003','Engineering Mathematics',     'Sem 6',65),
('1005','T003','Engineering Mathematics',     'Sem 5',70);

-- ── Step 5: Verify ────────────────────────────────────────────────────────
SELECT rollno, name, teacher_id, attendance
  FROM student ORDER BY rollno;

SELECT student_id, teacher_id, subject, semester, marks
  FROM marks ORDER BY student_id, semester;

SELECT 'SUCCESS: Run fix_existing_database.sql done. Restart Java app.' AS Result;
