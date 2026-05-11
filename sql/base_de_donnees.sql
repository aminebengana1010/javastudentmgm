IF DB_ID('SuiviPresenceSimple') IS NULL
BEGIN
    CREATE DATABASE SuiviPresenceSimple;
END
GO

USE SuiviPresenceSimple;
GO

IF OBJECT_ID('Presence', 'U') IS NOT NULL DROP TABLE Presence;
IF OBJECT_ID('Notification', 'U') IS NOT NULL DROP TABLE Notification;
IF OBJECT_ID('Seance', 'U') IS NOT NULL DROP TABLE Seance;
IF OBJECT_ID('Cours', 'U') IS NOT NULL DROP TABLE Cours;
IF OBJECT_ID('Etudiant', 'U') IS NOT NULL DROP TABLE Etudiant;
IF OBJECT_ID('Classe', 'U') IS NOT NULL DROP TABLE Classe;
IF OBJECT_ID('Professeur', 'U') IS NOT NULL DROP TABLE Professeur;
GO

CREATE TABLE Professeur (
    id_professeur INT IDENTITY(1,1) PRIMARY KEY,
    nom NVARCHAR(100) NOT NULL,
    prenom NVARCHAR(100) NOT NULL,
    email NVARCHAR(150) NOT NULL UNIQUE,
    mot_de_passe NVARCHAR(100) NOT NULL,
    est_admin BIT NOT NULL DEFAULT 0
);
GO

CREATE TABLE Classe (
    id_classe INT IDENTITY(1,1) PRIMARY KEY,
    nom NVARCHAR(50) NOT NULL,
    filiere NVARCHAR(100) NOT NULL
);
GO

CREATE TABLE Etudiant (
    id_etudiant INT IDENTITY(1,1) PRIMARY KEY,
    nom NVARCHAR(100) NOT NULL,
    prenom NVARCHAR(100) NOT NULL,
    email NVARCHAR(150) NULL,
    code_etudiant NVARCHAR(50) NOT NULL UNIQUE,
    id_classe INT NOT NULL,
    FOREIGN KEY (id_classe) REFERENCES Classe(id_classe)
);
GO

CREATE TABLE Cours (
    id_cours INT IDENTITY(1,1) PRIMARY KEY,
    nom NVARCHAR(100) NOT NULL,
    jour NVARCHAR(30) NOT NULL,
    heure NVARCHAR(30) NOT NULL,
    id_classe INT NOT NULL,
    id_professeur INT NOT NULL,
    FOREIGN KEY (id_classe) REFERENCES Classe(id_classe),
    FOREIGN KEY (id_professeur) REFERENCES Professeur(id_professeur)
);
GO

CREATE TABLE Seance (
    id_seance INT IDENTITY(1,1) PRIMARY KEY,
    id_cours INT NOT NULL,
    date_seance DATE NOT NULL,
    FOREIGN KEY (id_cours) REFERENCES Cours(id_cours)
);
GO

CREATE TABLE Presence (
    id_presence INT IDENTITY(1,1) PRIMARY KEY,
    id_etudiant INT NOT NULL,
    id_seance INT NOT NULL,
    statut NVARCHAR(20) NOT NULL,
    FOREIGN KEY (id_etudiant) REFERENCES Etudiant(id_etudiant),
    FOREIGN KEY (id_seance) REFERENCES Seance(id_seance)
);
GO

CREATE TABLE Notification (
    id_notification INT IDENTITY(1,1) PRIMARY KEY,
    id_etudiant INT NOT NULL,
    message NVARCHAR(200) NOT NULL,
    FOREIGN KEY (id_etudiant) REFERENCES Etudiant(id_etudiant)
);
GO

INSERT INTO Professeur (nom, prenom, email, mot_de_passe, est_admin)
VALUES
('Systeme', 'Admin', 'admin@emsi.ma', 'admin123', 1),
('El Gourari', 'Siti Hajar', 'prof@emsi.ma', 'prof123', 0);
GO

INSERT INTO Classe (nom, filiere)
VALUES
('GL-1A', 'Genie Logiciel'),
('GL-2B', 'Genie Logiciel');
GO

INSERT INTO Etudiant (nom, prenom, email, code_etudiant, id_classe)
VALUES
('Sabri', 'Salma', 's.sabri@etudiant.ma', 'ETU001', 1),
('Benghana', 'Amine', 'a.benghana@etudiant.ma', 'ETU002', 1),
('Karimi', 'Youssef', 'y.karimi@etudiant.ma', 'ETU003', 1),
('Tahiri', 'Nadia', 'n.tahiri@etudiant.ma', 'ETU004', 2),
('Ziani', 'Omar', 'o.ziani@etudiant.ma', 'ETU005', 2);
GO

INSERT INTO Cours (nom, jour, heure, id_classe, id_professeur)
VALUES
('Algorithmique', 'Lundi', '08:00-10:00', 1, 2),
('Base de donnees', 'Mercredi', '10:00-12:00', 1, 2),
('Programmation Java', 'Vendredi', '14:00-16:00', 1, 2),
('Reseaux', 'Mardi', '08:00-10:00', 2, 2);
GO

INSERT INTO Seance (id_cours, date_seance)
VALUES
(1, '2026-05-01'),
(1, '2026-05-02'),
(2, '2026-05-03'),
(3, '2026-05-04');
GO

INSERT INTO Presence (id_etudiant, id_seance, statut)
VALUES
(1, 1, 'Present'),
(2, 1, 'Absent'),
(3, 1, 'Retard'),
(1, 2, 'Present'),
(2, 2, 'Absent'),
(4, 3, 'Present'),
(5, 4, 'Justifie');
GO

INSERT INTO Notification (id_etudiant, message)
VALUES
(2, 'Tu as deux absences.'),
(3, 'Attention au retard.');
GO


