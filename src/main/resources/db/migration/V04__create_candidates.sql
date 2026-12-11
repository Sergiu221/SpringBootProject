CREATE TABLE candidates (
    cnp            BIGINT NOT NULL,
    first_name     VARCHAR(255),
    last_name      VARCHAR(255),
    high_school    VARCHAR(255),
    bac_grade      DOUBLE PRECISION,
    bac_best_grade DOUBLE PRECISION,
    status_exam    VARCHAR(255),
    category_id    INTEGER,
    PRIMARY KEY (cnp),
    CONSTRAINT fk_candidates_category FOREIGN KEY (category_id) REFERENCES categories (id)
);
