-- ===============================
-- USERS
-- ===============================
INSERT INTO users (full_name, email, password, role) VALUES
('Student One', 'student@test.com', 'password', 'STUDENT'),
('Student Two', 'student2@test.com', 'password', 'STUDENT'),
('Instructor One', 'instructor@test.com', 'password', 'INSTRUCTOR'),
('Admin User', 'admin@test.com', 'password', 'ADMIN');

-- ===============================
-- INSTRUCTOR APPLICATIONS
-- ===============================
INSERT INTO instructor_applications (user_id, status)
SELECT id, 'APPROVED' FROM users WHERE role = 'INSTRUCTOR';

-- ===============================
-- COURSES
-- ===============================
INSERT INTO courses (title, description, instructor_id, status) VALUES
(
 'Angular Mastery',
 'Complete Angular course from basics to advanced.',
 (SELECT id FROM users WHERE email = 'instructor@test.com'),
 'PUBLISHED'
),
(
 'Spring Boot Fundamentals',
 'Build REST APIs with Spring Boot.',
 (SELECT id FROM users WHERE email = 'instructor@test.com'),
 'PUBLISHED'
);

-- ===============================
-- COURSE SECTIONS
-- ===============================
INSERT INTO course_sections (course_id, title, position)
SELECT id, 'Introduction', 1 FROM courses;

INSERT INTO course_sections (course_id, title, position)
SELECT id, 'Core Concepts', 2 FROM courses;

-- ===============================
-- LESSONS
-- ===============================
INSERT INTO lessons (section_id, title, content_type, duration_seconds)
SELECT id, 'Welcome & Overview', 'VIDEO', 300 FROM course_sections;

INSERT INTO lessons (section_id, title, content_type, duration_seconds)
SELECT id, 'Getting Started', 'VIDEO', 600 FROM course_sections;

-- ===============================
-- ENROLLMENTS
-- ===============================
INSERT INTO enrollments (user_id, course_id)
SELECT
u.id,
c.id
FROM users u, courses c
WHERE u.email = 'student@test.com';

-- ===============================
-- LESSON PROGRESS
-- ===============================
INSERT INTO lesson_progress (user_id, lesson_id, watched_seconds, completed)
SELECT
u.id,
l.id,
120,
false
FROM users u, lessons l
WHERE u.email = 'student@test.com';

-- ===============================
-- COURSE RATINGS
-- ===============================
INSERT INTO course_ratings (course_id, user_id, rating, review)
SELECT
c.id,
u.id,
5,
'Excellent course, very clear explanations!'
FROM users u, courses c
WHERE u.email = 'student@test.com';

-- ===============================
-- REVIEW REPLIES
-- ===============================
INSERT INTO review_replies (rating_id, user_id, reply)
SELECT
r.id,
u.id,
'Thank you for the feedback!'
FROM course_ratings r, users u
WHERE u.role = 'INSTRUCTOR';

-- ===============================
-- REVIEW REACTIONS
-- ===============================
INSERT INTO review_reactions (rating_id, reaction)
SELECT id, 'HELPFUL' FROM course_ratings;

-- ===============================
-- REVIEW ATTACHMENTS
-- ===============================
INSERT INTO review_attachments (rating_id, file_url)
SELECT id, 'https://example.com/review-image.png' FROM course_ratings;

-- ===============================
-- ANNOUNCEMENTS
-- ===============================
INSERT INTO announcements (title, content, created_by)
SELECT
'Welcome to the Platform',
'We are excited to launch our learning platform!',
id
FROM users WHERE role = 'ADMIN';

-- ===============================
-- ANNOUNCEMENT READS
-- ===============================
INSERT INTO announcement_reads (announcement_id, user_id, read_at)
SELECT
a.id,
u.id,
CURRENT_TIMESTAMP
FROM announcements a, users u
WHERE u.role = 'STUDENT';

-- ===============================
-- CART ITEMS
-- ===============================
INSERT INTO cart_items (user_id, course_id)
SELECT
u.id,
c.id
FROM users u, courses c
WHERE u.email = 'student2@test.com';

-- ===============================
-- COUPONS
-- ===============================
INSERT INTO coupons (code, discount_percent) VALUES
('WELCOME10', 10),
('SPRING20', 20);

-- ===============================
-- COUPON REDEMPTIONS
-- ===============================
INSERT INTO coupon_redemptions (coupon_id, user_id)
SELECT
c.id,
u.id
FROM coupons c, users u
WHERE c.code = 'WELCOME10'
AND u.email = 'student@test.com';

-- ===============================
-- PAYMENT METHODS
-- ===============================
INSERT INTO payment_methods (user_id, type)
SELECT id, 'CARD' FROM users WHERE role = 'STUDENT';

-- ===============================
-- PAYMENTS
-- ===============================
INSERT INTO payments (user_id, amount, status)
SELECT id, 49.99, 'PAID'
FROM users WHERE email = 'student@test.com';

-- ===============================
-- SUBSCRIPTIONS
-- ===============================
INSERT INTO subscriptions (user_id, plan, active)
SELECT id, 'PRO', true
FROM users WHERE email = 'student@test.com';

-- ===============================
-- LESSON NOTES
-- ===============================
INSERT INTO lesson_notes (lesson_id, user_id, note)
SELECT
l.id,
u.id,
'Important concept, revise later.'
FROM lessons l, users u
WHERE u.email = 'student@test.com';

-- ===============================
-- FINAL EXAMS
-- ===============================
INSERT INTO final_exams (course_id, title)
SELECT id, 'Final Assessment'
FROM courses;

-- ===============================
-- EXAM ATTEMPTS
-- ===============================
INSERT INTO exam_attempts (exam_id, user_id, score)
SELECT
e.id,
u.id,
85
FROM final_exams e, users u
WHERE u.email = 'student@test.com';

-- ===============================
-- CERTIFICATES
-- ===============================
INSERT INTO certificates (user_id, course_id)
SELECT
u.id,
c.id
FROM users u, courses c
WHERE u.email = 'student@test.com';

-- ===============================
-- SKILLS ASSESSMENTS
-- ===============================
INSERT INTO skills_assessments (user_id, score)
SELECT id, 78 FROM users WHERE email = 'student@test.com';

-- ===============================
-- STUDY PLANS
-- ===============================
INSERT INTO study_plans (user_id, plan)
SELECT id, 'Study 1 hour daily, complete 1 lesson per day.'
FROM users WHERE email = 'student@test.com';

-- ===============================
-- COURSE PROJECTS
-- ===============================
INSERT INTO course_projects (course_id, title)
SELECT id, 'Capstone Project'
FROM courses;

-- ===============================
-- PROJECT RUBRIC SCORES
-- ===============================
INSERT INTO project_rubric_scores (project_id, score)
SELECT id, 90 FROM course_projects;

-- ===============================
-- COHORTS
-- ===============================
INSERT INTO cohorts (course_id, name)
SELECT id, 'January Cohort'
FROM courses;

-- ===============================
-- COHORT SESSIONS
-- ===============================
INSERT INTO cohort_sessions (cohort_id, scheduled_at)
SELECT id, CURRENT_TIMESTAMP + INTERVAL '7 days'
FROM cohorts;

-- ===============================
-- COHORT POSTS
-- ===============================
INSERT INTO cohort_posts (cohort_id, user_id, content)
SELECT
c.id,
u.id,
'Excited to start this cohort!'
FROM cohorts c, users u
WHERE u.email = 'student@test.com';

-- ===============================
-- COHORT POST REACTIONS
-- ===============================
INSERT INTO cohort_post_reactions (post_id, reaction)
SELECT id, 'LIKE' FROM cohort_posts;

-- ===============================
-- COHORT POST ATTACHMENTS
-- ===============================
INSERT INTO cohort_post_attachments (post_id, file_url)
SELECT id, 'https://example.com/cohort-file.pdf'
FROM cohort_posts;

-- ===============================
-- ADMIN AUDIT LOGS
-- ===============================
INSERT INTO admin_audit_logs (admin_id, action)
SELECT
id,
'Approved instructor application'
FROM users WHERE role = 'ADMIN';
