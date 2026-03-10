create table users(

    id bigserial primary key,
    name varchar(100) not null,
    email varchar(100) not null unique,
    password varchar(300) not null

);