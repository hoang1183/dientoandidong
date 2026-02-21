IF DB_ID('chatserver') IS NULL
    CREATE DATABASE chatserver;
GO
USE chatserver;
GO

IF OBJECT_ID('users','U') IS NOT NULL DROP TABLE users;
GO
CREATE TABLE users(
    username VARCHAR(50) PRIMARY KEY,
    password VARCHAR(50)
);
GO

INSERT INTO users VALUES ('admin','123'),('user','123');
GO

IF OBJECT_ID('messages','U') IS NOT NULL DROP TABLE messages;
GO
CREATE TABLE messages(
    id INT IDENTITY(1,1) PRIMARY KEY,
    sender VARCHAR(50),
    content NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE()
);
GO

UPDATE users
SET password = '123456'
WHERE password = '123';
