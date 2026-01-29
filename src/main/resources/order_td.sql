create table if not exists "Order"(
                                      id serial primary key,
                                      reference varchar(255) not null,
                                      creation_datetime timestamp default now()
);

create table if not exists DishOrder(
                                        id serial primary key,
                                        id_order int,
                                        id_dish int,
                                        quantity int,
                                        foreign key (id_order) references "Order"(id),
                                        foreign key (id_dish) references dish(id)
);

ALTER TABLE "Order"
    ADD COLUMN IF NOT EXISTS table_id INTEGER NOT NULL;

ALTER TABLE "Order"
    ADD COLUMN IF NOT EXISTS seat_datetime TIMESTAMP without time zone

ALTER TABLE "Order"
    ADD COLUMN IF NOT EXISTS leave_datetime TIMESTAMP without time zone;

ALTER TABLE "Order"
    ADD CONSTRAINT fk_order_table
        FOREIGN KEY (table_id) REFERENCES restaurant_table(id);

CREATE INDEX IF NOT EXISTS idx_order_table_datetime
    ON "Order"(table_id, seat_datetime, leave_datetime);