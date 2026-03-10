create table topics(

    id bigserial primary key,
    title varchar(200) not null,
    message text not null,
    creation_date timestamp not null default now(),
    status varchar(50) not null default 'OPEN',
    author_id bigint not null,
    course varchar (50) not null,

    constraint fk_topics_author_id foreign key (author_id) references users(id)

);