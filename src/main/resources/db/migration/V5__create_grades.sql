CREATE TABLE grades (
    cnp                BIGINT NOT NULL,
    first_grade        DOUBLE PRECISION,
    name_professor_one VARCHAR(255),
    second_grade       DOUBLE PRECISION,
    name_professor_two VARCHAR(255),
    PRIMARY KEY (cnp),
    CONSTRAINT fk_grades_candidate FOREIGN KEY (cnp) REFERENCES candidates (cnp)
);
