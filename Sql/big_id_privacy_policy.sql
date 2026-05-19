create table if not exists big_id_privacy_policy(
privacy_policy_id bigint not null,
policy_name varchar(255) null,
policy_version varchar(255) null,
policy_owner varchar(255) null,
applicable_region varchar(255) null,
published_date varchar(255) null,
review_date varchar(255) null,
status varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint big_id_privacy_policy_pk primary key(privacy_policy_id));