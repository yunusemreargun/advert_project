create table campaign (end_date date, start_date date, id bigint identity not null, description varchar(255), name varchar(255), primary key (id));
create table customer (employee_id bigint, id bigint identity not null, address varchar(255), name varchar(255), phone varchar(255), primary key (id));
create table employee (id bigint identity not null, duties varchar(255), name varchar(255), role varchar(255), primary key (id));
create table payment (amount float(53), payment_date date, customer_id bigint, id bigint identity not null, primary key (id));
alter table customer add constraint FKiv4yye896nrvevqc0vpmmskmn foreign key (employee_id) references employee;
alter table payment add constraint FKby2skjf3ov608yb6nm16b49lg foreign key (customer_id) references customer;
