CREATE DATABASE project;
USE project;
CREATE TABLE rcm (
    Machine_Id INT PRIMARY KEY,
    Location VARCHAR(255),
    Material_Rate VARCHAR(1000),
    Capacity DOUBLE,
    UsedCapacity DOUBLE,
    LastEmptyTime VARCHAR(30),
    Balance DOUBLE
);
CREATE TABLE billlog (
    Machine_Id INT,
    Weight DOUBLE,
    Date DATETIME,
    TotalAmount DOUBLE
);
INSERT INTO rcm
(Machine_Id, Location, Material_Rate, Capacity, UsedCapacity, LastEmptyTime, Balance)
VALUES
(1, 'Test Location', 'Glass:1.0,Plastic:3.0', 100.0, 12.5,
 '2026-12-03 12:00:00', 50.0);
INSERT INTO billlog (Machine_Id, Weight, Date, TotalAmount)
VALUES
(1, 12.5, '2026-12-03 12:00:00', 5.0);
