CREATE USER "pg-tickets-sales" WITH PASSWORD 'ticktets-sales-password';

CREATE DATABASE "tickets-sales";
ALTER DATABASE "tickets-sales" OWNER TO "pg-tickets-sales";