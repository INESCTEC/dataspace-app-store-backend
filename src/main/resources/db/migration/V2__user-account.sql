drop table if exists user_account;

create table user_account (
    id varchar(36) not null,
    email varchar(256) not null,
    password varchar(128) not null,
    country varchar(128),
    zip_code varchar(48),
    notification_token varchar(128),
    household integer,
    children integer,
    version integer,
    created_date timestamp,
    update_date timestamp,
    primary key (id)
);