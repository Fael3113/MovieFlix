ALTER TABLE users
    ADD CONSTRAINT uk_users_email UNIQUE (email);

ALTER TABLE category
    ADD CONSTRAINT uk_category_name UNIQUE (name);

ALTER TABLE streaming
    ADD CONSTRAINT uk_streaming_name UNIQUE (name);

ALTER TABLE movie
    ADD CONSTRAINT uk_movie_title UNIQUE (title)
