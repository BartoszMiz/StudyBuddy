
CREATE DATABASE IF NOT EXISTS study_buddy
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE study_buddy;


CREATE TABLE IF NOT EXISTS Student (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Email VARCHAR(255) NOT NULL UNIQUE,
    Username VARCHAR(255) NOT NULL UNIQUE,
    Password VARCHAR(255) NOT NULL,
    Biography VARCHAR(500),
    ProfilePicUrl VARCHAR(1000),
    RegistrationDate DATE NOT NULL,
    IsVerified BOOLEAN NOT NULL
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS Category (
    Name VARCHAR(255) PRIMARY KEY
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS `Post` (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Title VARCHAR(255),
    Body VARCHAR(2000) NOT NULL,
    CategoryName VARCHAR(255) NOT NULL,
    ParentId INT,
    Creator INT NOT NULL,

    CONSTRAINT fk_post_category
        FOREIGN KEY (CategoryName) REFERENCES Category(Name),

    CONSTRAINT fk_post_parent
        FOREIGN KEY (ParentId) REFERENCES Post(Id)
        ON DELETE CASCADE,

    CONSTRAINT fk_post_creator
        FOREIGN KEY (Creator) REFERENCES Student(Id)
        ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS `Like` (
    StudentId INT NOT NULL,
    PostId INT NOT NULL,
    AddedOn DATE NOT NULL,

    PRIMARY KEY (StudentId, PostId),

    CONSTRAINT fk_like_student
        FOREIGN KEY (StudentId) REFERENCES Student(Id)
        ON DELETE CASCADE,

    CONSTRAINT fk_like_post
        FOREIGN KEY (PostId) REFERENCES Post(Id)
        ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS Message (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Sender INT NOT NULL,
    Recipient INT NOT NULL,
    Content VARCHAR(2000) NOT NULL,
    SentAt DATETIME NOT NULL,

    CONSTRAINT fk_message_sender
        FOREIGN KEY (Sender) REFERENCES Student(Id)
        ON DELETE CASCADE,

    CONSTRAINT fk_message_recipient
        FOREIGN KEY (Recipient) REFERENCES Student(Id)
        ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS PostAttachment (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Url VARCHAR(1000) NOT NULL,
    DataType VARCHAR(255) NOT NULL,
    PostId INT NOT NULL,

    CONSTRAINT fk_post_attachment
        FOREIGN KEY (PostId) REFERENCES Post(Id)
        ON DELETE CASCADE
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS MessageAttachment (
    Id INT AUTO_INCREMENT PRIMARY KEY,
    Url VARCHAR(1000) NOT NULL,
    DataType VARCHAR(255) NOT NULL,
    MessageId INT NOT NULL,

    CONSTRAINT fk_message_attachment
        FOREIGN KEY (MessageId) REFERENCES Message(Id)
        ON DELETE CASCADE
) ENGINE=InnoDB;
