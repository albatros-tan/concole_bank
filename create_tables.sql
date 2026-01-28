create table users
(
	user_id SERIAL primary key,
	first_name varchar(20) not null,
	sur_name varchar(40) not null,
	email varchar(254) not null unique,
	phone varchar(20) not null unique,
	password varchar(32) not null
);

create table account
(
	account_id SERIAL primary key,
	user_id Int not null references users(user_id) on delete cascade,
	nickname varchar(20) not null,
	photo varchar(255) null,
	priority bool not null default false,
	state varchar(7) not null check (state in ('active', 'blocked', 'deleted')),
	created_at TIMESTAMP not null default NOW(),
	updated_at TIMESTAMP not null default NOW()
);

comment on column account.photo is 'The path to the file or the link to the data storage';

create table devices
(
	device_id SERIAL primary key,
	user_id Int not null references users(user_id) on delete cascade,
	platform varchar(7) not null check (platform in ('mobile', 'desktop', 'browser')),
	tech_num varchar(120) not null default 'undefined'
);

create table chats
(
	chat_id SERIAL primary key,
	type_chat varchar(8) not null check (type_chat in ('personal', 'group')),
	title varchar(60) not null default 'Чат'
);

create table chats_account_mapping
(
	chat_id Int not null references chats(chat_id),
	account_id Int references account(account_id) on delete set null
);

create table messages
(
	message_id SERIAL primary key,
	chat_id Int not null references chats(chat_id),
	reply Int null references account(account_id) on delete set null,
	message text null,
	file varchar(255) null,
	image varchar(255) null
);

comment on column messages.file is 'The path to the file or the link to the data storage';
comment on column messages.image is 'The path to the file or the link to the data storage';


