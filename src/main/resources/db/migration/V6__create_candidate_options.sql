CREATE TABLE candidate_options (
    cnp              BIGINT       NOT NULL,
    admission_option VARCHAR(255) NOT NULL,
    priority         INTEGER,
    PRIMARY KEY (admission_option, cnp),
    CONSTRAINT fk_candidate_options_candidate FOREIGN KEY (cnp) REFERENCES candidates (cnp)
);
