CREATE TABLE admission_results (
    cnp         BIGINT NOT NULL,
    test_grade  DOUBLE PRECISION,
    final_grade DOUBLE PRECISION,
    list_name   VARCHAR(255),
    PRIMARY KEY (cnp),
    CONSTRAINT fk_admission_results_candidate FOREIGN KEY (cnp) REFERENCES candidates (cnp)
);
