CREATE TABLE stables
(
    id           UUID    NOT NULL,
    owner_id     UUID    NOT NULL,
    discoverable BOOLEAN NOT NULL,
    version      BIGINT  NOT NULL,
    CONSTRAINT pk_stables PRIMARY KEY (id)
);

ALTER TABLE stables
    ADD CONSTRAINT uc_stables_owner UNIQUE (owner_id);

ALTER TABLE stables
    ADD CONSTRAINT fk_stables_owner
        FOREIGN KEY (owner_id) REFERENCES users (id);