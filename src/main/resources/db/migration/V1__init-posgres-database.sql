DROP TABLE IF EXISTS eco_tip;

drop table if exists user_account;

drop table if exists data_item;

drop table if exists recommendation;

CREATE TABLE eco_tip (
    id varchar(36) not null,
    active_date date not null,
    type varchar(36) not null,
    title varchar(128) not null,
    description varchar(255) not null,
    version integer,
    created_date timestamp,
    update_date timestamp,
    primary key (id)
);

create table user_account (
    id varchar(36) not null,
    country varchar(128),
    city varchar(128),
    zip_code varchar(48),
    notification_token varchar(128),
    version integer,
    created_date timestamp,
    update_date timestamp,
    primary key (id)
);

create table recommendation (
    id varchar(36) not null,
    country_code varchar(3),
    country_name varchar(128),
    created_by varchar(128),
    created_at timestamp,
    start_datetime timestamp,
    end_datetime timestamp,
    primary key (id)
);

create table data_item (
    id varchar(36) not null,
    datetime timestamp,
    drr decimal(10, 3),
    reserve decimal(10, 3),
    risk_evaluation varchar(48),
    risk_level integer,
    origin varchar(48),
    recommendation_id varchar(36),
    primary key (id),
    constraint fk_data_item
        foreign key (recommendation_id)
            references recommendation(id)
            on delete cascade
);