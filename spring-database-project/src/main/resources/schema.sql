create table if not exists book(
id int auto_increment primary key,
title varchar(255) not null,
author varchar(255) not null,
about text,
language varchar(250),
available boolean default true,
price_for_day int);


create table if not exists users(
user_id int auto_increment primary key,
name varchar(20) not null,
email varchar(50) unique not null,
city varchar(100),
password varchar(50) not null
);


create table if not exists issued_book(
ib_id int auto_increment primary key,
user_id int,
book_id int,
issued_date Date,
price_total int,
issue_for_day int,
submit_date Date,
returned boolean default false,
penalty_amount int default 0,
foreign key(book_id) references book(id),
foreign key(user_id) references users(user_id)
);