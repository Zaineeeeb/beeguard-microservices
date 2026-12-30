CREATE TABLE rucher (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        nom VARCHAR(255) NOT NULL,
                        region VARCHAR(255) NOT NULL,
                        email VARCHAR(255) NOT NULL
);

CREATE TABLE ruche (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       code VARCHAR(255) NOT NULL UNIQUE,
                       fleur VARCHAR(255) NOT NULL,
                       temp_min DOUBLE NOT NULL,
                       temp_max DOUBLE NOT NULL,
                       poids_cible DOUBLE NOT NULL,
                       rucher_id BIGINT NOT NULL,
                       CONSTRAINT fk_ruche_rucher FOREIGN KEY (rucher_id) REFERENCES rucher(id)
);