CREATE USER "pg-tickets-notification" WITH PASSWORD 'ticktets-notification-password';

CREATE DATABASE "tickets-notification";
ALTER DATABASE "tickets-notification" OWNER TO "pg-tickets-notification";