CREATE DATABASE alzheimer_db;

USE alzheimer_db;

CREATE TABLE patients(
id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(50),
age INT,
gender VARCHAR(10),
mmse_score INT,
lstm_score FLOAT,
heart_rate INT,
bp VARCHAR(20),
sleep_rate INT,
genetic_details VARCHAR(100),
stage VARCHAR(50)
);  