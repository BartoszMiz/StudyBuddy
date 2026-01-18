USE study_buddy;


INSERT INTO Student (Email, Username, Password, Biography, ProfilePicUrl, RegistrationDate, IsVerified)
VALUES
('123213@student.pwr.edu.pl', 'alice', 'hashed_pass_1', 'CS student', NULL, '2021-01-10', TRUE),
('123721@student.pwr.edu.pl', 'bob', 'hashed_pass_2', 'I love derivatives', NULL, '2024-01-12', TRUE),
('897879@student.pwr.edu.pl', 'carol', 'hashed_pass_3', 'Jobless', NULL, '2025-03-15', TRUE);


INSERT INTO Category (Name)
VALUES
('Programming'),
('Mathematics'),
('Exams'),
('University Life'),
('Professors');


INSERT INTO Post (Title, Body, CategoryName, ParentId, Creator)
VALUES
('How to study efficiently', 'Share your best study tips', 'University Life', NULL, 1),
('Best resources for Calculus', 'Looking for good calculus books.', 'Mathematics', NULL, 2);


INSERT INTO Post (Title, Body, CategoryName, ParentId, Creator)
VALUES
(NULL, 'Pomodoro technique really works!', 'University Life', 1, 2),
(NULL, 'I recommend Kolodziejczyk lectures', 'Mathematics', 2, 3);


INSERT INTO `Like` (StudentId, PostId, AddedOn)
VALUES
(2, 1, '2025-01-01'),
(3, 1, '2025-01-02'),
(1, 2, '2025-01-03');



INSERT INTO Message (Sender, Recipient, Content, SentAt)
VALUES
(1, 2, 'Hey Bob, do you have notes from last lecture?', NOW()),
(2, 1, 'Yes, I will send them later.', NOW());


INSERT INTO PostAttachment (Url, DataType, PostId)
VALUES
('https://example.com/study_tips.pdf', 'application/pdf', 1);


INSERT INTO MessageAttachment (Url, DataType, MessageId)
VALUES
('https://example.com/notes.pdf', 'application/pdf', 1);
