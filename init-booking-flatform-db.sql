
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE manga (
    id SERIAL PRIMARY KEY,
    name INTEGER NOT NULL,
    friendly_name VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    status INTEGER NOT NULL,
    description VARCHAR(255) NOT NULL,
    created_at INTEGER NOT NULL,
    update_at INTEGER NOT NULL,
    view INTEGER NOT NULL,
    exists INTEGER NOT NULL,
    "like" INTEGER NOT NULL,
    follower INTEGER NOT NULL,
    allow_age INTEGER NOT NULL,
    img VARCHAR(255) NOT NULL,
    slug VARCHAR(255) NOT NULL
);



CREATE TABLE manga_chapter (
    id SERIAL PRIMARY KEY,
    id_manga INTEGER NOT NULL,
    name VARCHAR(255) NOT NULL,
    friendly_name VARCHAR(255) NOT NULL,
    type VARCHAR(255) NOT NULL,
    added_at INTEGER NOT NULL,
    exists INTEGER NOT NULL,
    mangaid INTEGER NOT NULL,
    mangastatus INTEGER NOT NULL,
    mangaslug VARCHAR(255) NOT NULL,
    CONSTRAINT fk_chapter_manga FOREIGN KEY (mangaid) REFERENCES manga(id)
);

CREATE TABLE manga_image (
    id SERIAL PRIMARY KEY, 
    id_manga INTEGER NOT NULL,
    id_chapter INTEGER NOT NULL,
    name VARCHAR(255) NOT NULL,
    page INTEGER NOT NULL,
    mangaid INTEGER NOT NULL,
    mangastatus INTEGER NOT NULL,
    mangaslug VARCHAR(255) NOT NULL,
    CONSTRAINT fk_image_manga FOREIGN KEY (mangaid) REFERENCES manga_chapter(id)
);

CREATE TABLE manga_option (
    id SERIAL PRIMARY KEY,
    id_manga INTEGER NOT NULL,
    option_key VARCHAR(255) NOT NULL,
    option_value VARCHAR(255) NOT NULL,
    mangaid INTEGER NOT NULL,
    mangastatus INTEGER NOT NULL,
    mangaslug VARCHAR(255) NOT NULL,
    CONSTRAINT fk_option_manga FOREIGN KEY (mangaid) REFERENCES manga(id)
);

CREATE TABLE user_historys (
    id SERIAL PRIMARY KEY,
    page INTEGER NOT NULL,
    update_at INTEGER NOT NULL,
    usersid INTEGER NOT NULL,
    mangaid INTEGER NOT NULL,
    manga_chapterid INTEGER NOT NULL,
    mangastatus INTEGER NOT NULL,
    mangaslug VARCHAR(255) NOT NULL,
    CONSTRAINT fk_history_users FOREIGN KEY (usersid) REFERENCES users(id),
    CONSTRAINT fk_history_manga FOREIGN KEY (mangaid) REFERENCES manga(id),
    CONSTRAINT fk_history_chapter FOREIGN KEY (manga_chapterid) REFERENCES manga_chapter(id)
);