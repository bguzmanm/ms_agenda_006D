create table agenda
(
    id         bigint primary key auto_increment,
    patient_id bigint      not null,
    doctor_id  bigint      not null,
    date       varchar(12) not null
);

insert into agenda (patient_id, doctor_id, date) values (1, 1, '2024-07-01'),
        (2, 1, '2024-07-02'),
        (3, 2, '2024-07-03');