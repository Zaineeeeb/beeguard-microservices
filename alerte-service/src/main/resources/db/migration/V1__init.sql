CREATE TABLE alerte (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        ruche_id BIGINT NOT NULL,
                        code_ruche VARCHAR(255) NOT NULL,
                        type_alerte VARCHAR(100) NOT NULL,
                        message VARCHAR(500) NOT NULL,
                        email_destinataire VARCHAR(255) NOT NULL,
                        resolu BOOLEAN NOT NULL,
                        date_creation DATETIME NOT NULL
);