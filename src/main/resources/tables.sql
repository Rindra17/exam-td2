
create table if not exists restaurant_table (
    id serial primary key,
    table_number integer not null unique check ( table_number > 0 )
);