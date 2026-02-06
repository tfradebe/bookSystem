CREATE TABLE books
(
    id     bigint(20) NOT NULL AUTO_INCREMENT,
    title  varchar(100) NOT NULL,
    author varchar(50)  NOT NULL,
    ISBN varchar(20) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_isbn (ISBN)
);