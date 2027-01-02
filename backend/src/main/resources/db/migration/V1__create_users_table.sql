CREATE TABLE users
(
    id            UUID         NOT NULL,
    first_name    VARCHAR(50)  NOT NULL,
    last_name     VARCHAR(50)  NOT NULL,
    email         VARCHAR(254) NOT NULL,
    phone_number  VARCHAR(9),
    password_hash VARCHAR(255) NOT NULL,
    role          VARCHAR(20)  NOT NULL,
    status        VARCHAR(20)  NOT NULL,
    version       BIGINT       NOT NULL,

    CONSTRAINT pk_users PRIMARY KEY (id),

    CONSTRAINT chk_users_role
        CHECK (role IN ('RIDER', 'STABLE_OWNER', 'ADMIN')),

    CONSTRAINT chk_users_status
        CHECK (status IN ('ACTIVE', 'BLOCKED'))
);

ALTER TABLE users
    ADD CONSTRAINT uc_users_email UNIQUE (email);