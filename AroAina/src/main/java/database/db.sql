CREATE DATABASE IF NOT EXISTS rev_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE rev_db;

CREATE TABLE IF NOT EXISTS patients (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    mail VARCHAR(150) NOT NULL,
    contact VARCHAR(30),
    poids DOUBLE,
    taille DOUBLE,
    groupe_sanguin VARCHAR(3),
    mot_de_passe VARCHAR(255)
);

