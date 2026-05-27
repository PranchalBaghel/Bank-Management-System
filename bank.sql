create database bank;
use bank;

create table Account(AccountId int primary key auto_increment,
AccountNumber varchar(20) unique not null,
AccountHolder varchar(100) not null ,
AccountType varchar(20) not null,
balance decimal(10,2) default 0.00,
PhoneNo varchar(10) unique,
Email varchar(50) unique
);