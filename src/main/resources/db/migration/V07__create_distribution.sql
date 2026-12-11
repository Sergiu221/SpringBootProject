CREATE TABLE distribution (
    cnp_candidate BIGINT  NOT NULL,
    id_hall       INTEGER NOT NULL,
    PRIMARY KEY (cnp_candidate, id_hall),
    CONSTRAINT fk_distribution_candidate FOREIGN KEY (cnp_candidate) REFERENCES candidates (cnp),
    CONSTRAINT fk_distribution_hall FOREIGN KEY (id_hall) REFERENCES halls (id)
);
