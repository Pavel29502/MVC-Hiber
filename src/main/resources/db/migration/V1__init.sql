
CREATE TABLE writer (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL
);

CREATE TABLE label (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE post (
    id SERIAL PRIMARY KEY,
    content TEXT NOT NULL,
    created TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated TIMESTAMP,
    writer_id INT REFERENCES writer(id)
);

CREATE TABLE post_label (
    post_id INT REFERENCES post(id),
    label_id INT REFERENCES label(id),
    PRIMARY KEY(post_id, label_id)
);