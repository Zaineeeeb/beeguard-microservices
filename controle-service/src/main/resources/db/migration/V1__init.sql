CREATE TABLE controle (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          ruche_id BIGINT NOT NULL,
                          temperature DOUBLE NOT NULL,
                          poids DOUBLE NOT NULL,
                          parasite BOOLEAN NOT NULL,
                          statut VARCHAR(50) NOT NULL,
                          score_sante INT NOT NULL,
                          recommandation VARCHAR(500) NOT NULL,
                          date_controle DATETIME NOT NULL
);