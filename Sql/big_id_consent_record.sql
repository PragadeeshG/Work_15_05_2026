create table if not exists big_id_consent_record(
consent_id bigint not null,
data_subject_id varchar(255) null,
consent_type varchar(255) null,
consent_source varchar(255) null,
granted_date varchar(255) null,
expiry_date varchar(255) null,
verified_by varchar(255) null,
status varchar(255) null,
constraint big_id_consent_record_pk primary key(consent_id));