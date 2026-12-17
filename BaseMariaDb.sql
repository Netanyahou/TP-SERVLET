
DROP DATABASE MEDICAL ;

CREATE DATABASE MEDICAL ;

USE MEDICAL ;

CREATE TABLE Patient (
    id INT PRIMARY KEY AUTO_INCREMENT ,
    nom VARCHAR ( 50 ) NOT NULL ,
    prenom VARCHAR ( 50 ) NOT NULL ,
    naissanceDate DATE NOT NULL ,
    lieuNaissance VARCHAR ( 50 ) NOT NULL ,
    genre CHAR ( 1 ) NOT NULL ,
    numTel BIGINT NULL ,
    cin BIGINT NULL ,
    adresse VARCHAR ( 50 ) NOT NULL
) ;




CREATE TABLE Specialite (
    id INT PRIMARY KEY AUTO_INCREMENT ,
    libelle VARCHAR ( 100 ) NOT NULL
) ;



CREATE TABLE Medecin (
    id INT PRIMARY KEY AUTO_INCREMENT ,
    nom VARCHAR ( 50 ) NOT NULL ,
    prenom VARCHAR ( 50 ) NOT NULL ,
    naissanceDate DATE NOT NULL ,
    lieuNaissance VARCHAR ( 50 ) NOT NULL ,
    genre CHAR ( 1 ) NOT NULL 
) ;


CREATE TABLE Medecin_Specialite (
    id INT PRIMARY KEY AUTO_INCREMENT ,
    id_medecin INT NOT NULL ,
    id_specialite INT NOT NULL ,
    FOREIGN KEY ( id_medecin )  REFERENCES Medecin(id) , 
    FOREIGN KEY ( id_specialite )  REFERENCES Specialite(id)
) ;


CREATE TABLE Etablissement_Medical (
    id INT PRIMARY KEY AUTO_INCREMENT , 
    libelle VARCHAR ( 100 ) NOT NULL 
) ;


CREATE TABLE Consultation (
    id INT PRIMARY KEY AUTO_INCREMENT ,
    id_medecin INT NOT NULL ,
    id_patient INT NOT NULL ,
    id_etablissement_medical INT NOT NULL ,
    dateConsultation DATE NOT NULL ,
    poids DECIMAL ( 5 , 2 ) NOT NULL , 
    temperature DECIMAL ( 5 , 2 ) NOT NULL , 
    systolique INT NOT NULL ,
    diastolique INT NOT NULL , 
    symptomes VARCHAR ( 400 ) NOT NULL , 
    diagnostique VARCHAR ( 400 ) NOT NULL , 
    FOREIGN KEY ( id_medecin ) REFERENCES Medecin ( id ) ,
    FOREIGN KEY ( id_patient ) REFERENCES Patient ( id ) ,
    FOREIGN KEY ( id_etablissement_medical ) REFERENCES Etablissement_Medical ( id ) 
) ;








INSERT INTO Patient ( nom, prenom, naissanceDate, lieuNaissance, genre, numTel, cin, adresse )
VALUES
( 'RAKOTO', 'Jean', '1995-04-12', 'Antananarivo', 'M', 341234567, 101051234567, 'Analakely' ),
( 'RAZAFINDRAKOTO', 'Marie', '2000-08-23', 'Antsirabe', 'F', 321234567, 201081234567, 'Andoharanofotsy' ),
( 'ANDRIAMAHERY', 'Paul', '1988-01-15', 'Toamasina', 'M', NULL, 301011234567, 'Ankadifotsy' ),
( 'RASOAMANANA', 'Sarah', '1998-11-05', 'Fianarantsoa', 'F', 341112223, NULL, 'Ambohipo' ),
( 'RAKOTOMALALA', 'David', '1992-06-30', 'Mahajanga', 'M', 331223344, 101061234568, 'Ankorondrano' ),
( 'RANDRIANARISOA', 'Clara', '2002-03-18', 'Antananarivo', 'F', NULL, NULL, 'Ivandry' ),
( 'RAZAFIMANANTSOA', 'Michel', '1985-09-09', 'Morondava', 'M', 341445566, 201091234569, 'Ampefiloha' ),
( 'ANDRIANJAFY', 'Julie', '1999-12-21', 'Ambositra', 'F', 321556677, 301121234570, 'Behoririka' ),
( 'RABEARIVELO', 'Patrick', '1990-02-14', 'Antsirabe', 'M', 331667788, NULL, 'Tsaralalana' ),
( 'RAKOTONIRINA', 'Lucie', '1996-07-07', 'Toliara', 'F', NULL, 101071234571, 'Anosy' ),
( 'RANDRIAMAMPIANINA', 'Eric', '1980-05-25', 'Antananarivo', 'M', 341778899, 201051234572, 'Ambohijatovo' ),
( 'RASOLOFO', 'Nathalie', '2001-10-10', 'Toamasina', 'F', 321889900, NULL, 'Ankadimbahoaka' ),
( 'RAZANAMPARANY', 'Henri', '1978-03-03', 'Fianarantsoa', 'M', 331990011, 301031234573, 'Faravohitra' ),
( 'ANDRIATSIMBA', 'Elodie', '1997-06-16', 'Antananarivo', 'F', NULL, 101061234574, 'Ambatoroka' ),
( 'RAKOTOVAO', 'Samuel', '1993-08-29', 'Mahajanga', 'M', 341001122, 201081234575, '67 Ha' ),
( 'RAZAFINDRABE', 'Mireille', '2003-01-19', 'Antsirabe', 'F', 321112233, NULL, 'Antanimena' ),
( 'ANDRIAMANANTENA', 'Joseph', '1987-12-02', 'Toamasina', 'M', NULL, NULL, 'Anosibe' ),
( 'RAZANAKOTO', 'Esther', '1994-04-27', 'Antananarivo', 'F', 331223355, 301041234576, 'Ankadikely' ),
( 'RAVELOMANANTSOA', 'Daniel', '1982-11-11', 'Morondava', 'M', 341334466, 101111234577, 'Andavamamba' ),
( 'RAKOTONDRABE', 'Aina', '2004-09-14', 'Fianarantsoa', 'F', NULL, 201091234578, 'Mandrosoa' ),
( 'ANDRIAMBOLOLONA', 'Fabrice', '1991-02-08', 'Toliara', 'M', 321445577, NULL, 'Anjanahary' ),
( 'RASENDRAHASINA', 'Florence', '1989-07-22', 'Antananarivo', 'F', 331556688, 301071234579, 'Soarano' ),
( 'RAKOTONIAINA', 'Kevin', '2000-05-17', 'Antsirabe', 'M', NULL, NULL, 'Andohalo' ),
( 'RAZAFIMAMONJY', 'Vanessa', '1995-12-31', 'Toamasina', 'F', 341667799, 101121234580, 'Ambohimanarina' );






INSERT INTO Specialite ( libelle ) VALUES ( "Tanana" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Kibo" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Loha" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Tenda" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Fo" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Atidoha" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Sofina" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Vava" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Nify" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Orona" ) ;
INSERT INTO Specialite ( libelle ) VALUES ( "Hoditra" ) ;


























INSERT INTO Medecin ( nom, prenom, naissanceDate, lieuNaissance, genre )
VALUES
( 'RAKOTONDRASOA', 'Hery', '1978-03-15', 'Antananarivo', 'M' ),
( 'RAZAFINDRAMANANA', 'Voahangy', '1984-07-22', 'Antsirabe', 'F' ),
( 'ANDRIANARIVELO', 'Mamy', '1975-11-08', 'Toamasina', 'M' ),
( 'RASOAZANANY', 'Lalao', '1982-02-19', 'Fianarantsoa', 'F' ),
( 'RAKOTOMANGA', 'Tiana', '1980-09-12', 'Mahajanga', 'M' ),
( 'RANDRIANASOLO', 'Hanitra', '1987-04-26', 'Antananarivo', 'F' ),
( 'RAZAFINDRAKOTO', 'Feno', '1973-12-05', 'Toliara', 'M' ),
( 'ANDRIAMBOAVONJY', 'Nirina', '1989-06-14', 'Antsirabe', 'F' ),
( 'RAKOTONDRABE', 'Solofo', '1976-01-30', 'Antananarivo', 'M' ),
( 'RAVELOJAONA', 'Malala', '1985-10-17', 'Toamasina', 'F' ),
( 'RAZANAKOTO', 'Njaka', '1981-05-23', 'Fianarantsoa', 'M' ),
( 'ANDRIATSITOHAINA', 'Sahondra', '1979-08-11', 'Mahajanga', 'F' ),
( 'RAKOTONIAINA', 'Tahina', '1990-03-07', 'Antananarivo', 'M' ),
( 'RASOLOARISOA', 'Fanja', '1986-12-28', 'Morondava', 'F' ),
( 'RANDRIAMANANTENA', 'Toky', '1974-06-09', 'Antsirabe', 'M' ),
( 'RAZAFIMAHATRATRA', 'Mialy', '1988-01-21', 'Toamasina', 'F' ),
( 'ANDRIANJAFY', 'Haja', '1977-09-16', 'Fianarantsoa', 'M' ),
( 'RAKOTOVAO', 'Eliane', '1983-04-03', 'Toliara', 'F' ),
( 'RAZAFIMANANTSOA', 'Lova', '1972-11-25', 'Antananarivo', 'M' ),
( 'RAVAOARISOA', 'Hanta', '1987-07-13', 'Mahajanga', 'F' ),
( 'RAKOTOMALALA', 'Faniry', '1980-02-06', 'Antsirabe', 'M' ),
( 'ANDRIAMAMPIONONA', 'Voahirana', '1985-05-18', 'Antananarivo', 'F' ),
( 'RASENDRAHASINA', 'Kanto', '1976-08-29', 'Toamasina', 'M' ),
( 'RAZANABOLANA', 'Fara', '1991-01-12', 'Fianarantsoa', 'F' ),
( 'ANDRIANARISOA', 'Iary', '1979-10-04', 'Morondava', 'M' ),
( 'RAKOTOBE', 'Miora', '1988-06-20', 'Toliara', 'F' ),
( 'RANDRIANARISON', 'Nantenaina', '1975-03-27', 'Antananarivo', 'M' ),
( 'RAZAFINDRABE', 'Onja', '1986-09-08', 'Antsirabe', 'F' ),
( 'ANDRIAMALALA', 'Tsiry', '1982-12-16', 'Mahajanga', 'M' ),
( 'RAKOTONIRINA', 'Aina', '1989-05-31', 'Toamasina', 'F' );











INSERT INTO Medecin_Specialite ( id_medecin, id_specialite )
VALUES
( 1, 6 ),
( 1, 3 ),
( 2, 11 ),
( 3, 5 ),
( 4, 7 ),
( 4, 10 ),
( 4, 4 ),
( 5, 2 ),
( 6, 9 ),
( 6, 8 ),
( 7, 6 ),
( 7, 3 ),
( 8, 11 ),
( 9, 5 ),
( 10, 7 ),
( 10, 10 ),
( 10, 4 ),
( 11, 2 ),
( 12, 9 ),
( 12, 8 ),
( 13, 1 ),
( 13, 4 ),
( 14, 11 ),
( 15, 5 ),
( 16, 7 ),
( 16, 10 ),
( 17, 6 ),
( 17, 3 ),
( 18, 2 ),
( 19, 9 ),
( 20, 11 ),
( 20, 1 ),
( 21, 5 ),
( 22, 8 ),
( 22, 9 ),
( 23, 6 ),
( 24, 7 ),
( 24, 10 ),
( 24, 4 ),
( 25, 2 ),
( 26, 11 ),
( 27, 1 ),
( 27, 4 ),
( 28, 9 ),
( 28, 8 ),
( 29, 3 ),
( 29, 6 ),
( 30, 2 ),
( 30, 11 );








INSERT INTO Etablissement_Medical ( id, libelle )
VALUES
( 1, 'CHU Joseph Ravoahangy Andrianavalona - Antananarivo' ),
( 2, 'CHU Joseph Raseta Befelatanana - Antananarivo' ),
( 3, 'CHU Andohatapenaka - Antananarivo' ),
( 4, 'CHU Anosiala - Anosiala' ),
( 5, 'CHU Androva - Mahajanga' ),
( 6, 'CHU Mahavoky Atsimo - Mahajanga' ),
( 7, 'CHU Analankininina - Toamasina' ),
( 8, 'CHU Tambohobe - Fianarantsoa' ),
( 9, 'CHU Mitsinjo Betanimena - Toliara' ),
( 10, 'CHU Place Kabary - Antsiranana' );











INSERT INTO Consultation (
    id_medecin,
    id_patient,
    id_etablissement_medical,
    dateConsultation,
    poids,
    temperature,
    systolique,
    diastolique,
    symptomes,
    diagnostique
)
VALUES

-- ==================================================
-- PATIENTS 1, 2 ET 3 : AUCUNE CONSULTATION
-- ==================================================
-- Aucun INSERT pour ces trois patients.


-- ==================================================
-- PATIENTS 4, 5 ET 6 : 1 CONSULTATION CHACUN
-- ==================================================

( 1, 4, 1, '2026-01-12', 62.40, 36.70, 118, 76,
  'Fatigue legere depuis quelques jours',
  'Etat general stable' ),

( 2, 5, 2, '2026-01-18', 58.20, 37.10, 112, 72,
  'Toux seche et irritation de la gorge',
  'Rhinopharyngite probable' ),

( 3, 6, 3, '2026-02-03', 74.30, 36.80, 124, 80,
  'Douleurs lombaires apres un effort',
  'Lombalgie mecanique probable' ),


-- ==================================================
-- PATIENTS 7, 8 ET 9 : 2 CONSULTATIONS CHACUN
-- ==================================================

( 4, 7, 4, '2026-01-10', 68.50, 37.00, 120, 78,
  'Maux de tete occasionnels',
  'Cephalee a evaluer' ),

( 5, 7, 5, '2026-04-10', 68.10, 36.60, 118, 76,
  'Consultation de controle sans plainte majeure',
  'Evolution favorable' ),

( 6, 8, 6, '2026-02-14', 55.40, 38.00, 110, 70,
  'Toux et fievre moderee',
  'Syndrome infectieux respiratoire a evaluer' ),

( 7, 8, 7, '2026-05-14', 55.90, 36.70, 112, 72,
  'Visite de suivi sans plainte majeure',
  'Etat general stable' ),

( 8, 9, 8, '2026-03-05', 72.60, 37.20, 126, 82,
  'Douleurs abdominales legeres',
  'Troubles digestifs a evaluer' ),

( 9, 9, 9, '2026-06-05', 72.30, 36.80, 122, 80,
  'Controle apres traitement',
  'Amelioration des symptomes' ),


-- ==================================================
-- PATIENTS 10, 11 ET 12 : 3 CONSULTATIONS CHACUN
-- ==================================================

( 10, 10, 10, '2026-01-15', 64.20, 36.80, 116, 74,
  'Fatigue et manque de sommeil',
  'Fatigue a surveiller' ),

( 11, 10, 1, '2026-04-15', 64.50, 36.60, 118, 76,
  'Fatigue moins importante',
  'Evolution favorable' ),

( 12, 10, 2, '2026-08-15', 64.70, 36.70, 117, 75,
  'Consultation de suivi',
  'Etat general satisfaisant' ),

( 13, 11, 3, '2026-02-08', 59.80, 37.80, 114, 73,
  'Douleur de gorge et toux',
  'Infection respiratoire probable' ),

( 14, 11, 4, '2026-05-08', 60.10, 36.70, 116, 74,
  'Persistance legere de la toux',
  'Amelioration clinique' ),

( 15, 11, 5, '2026-09-08', 60.30, 36.60, 115, 74,
  'Consultation de controle',
  'Etat general stable' ),

( 16, 12, 6, '2026-03-12', 70.50, 37.30, 128, 84,
  'Maux de tete et fatigue',
  'Cephalee a evaluer' ),

( 17, 12, 7, '2026-06-12', 70.20, 36.80, 126, 82,
  'Maux de tete moins frequents',
  'Evolution favorable' ),

( 18, 12, 8, '2026-10-12', 70.40, 36.70, 124, 80,
  'Consultation periodique',
  'Etat general stable' ),


-- ==================================================
-- PATIENTS 13, 14 ET 15 : 4 CONSULTATIONS CHACUN
-- ==================================================

( 19, 13, 9, '2026-01-20', 76.30, 37.10, 130, 84,
  'Douleurs articulaires legeres',
  'Douleurs articulaires a evaluer' ),

( 20, 13, 10, '2026-04-20', 76.00, 36.70, 128, 82,
  'Douleurs moins importantes',
  'Evolution favorable' ),

( 21, 13, 1, '2026-07-20', 75.80, 36.60, 126, 82,
  'Controle des douleurs',
  'Amelioration clinique' ),

( 22, 13, 2, '2026-10-20', 76.10, 36.80, 124, 80,
  'Consultation de suivi',
  'Etat general stable' ),

( 23, 14, 3, '2026-02-11', 53.60, 38.20, 108, 70,
  'Fievre et douleurs musculaires',
  'Syndrome febrile a evaluer' ),

( 24, 14, 4, '2026-05-11', 53.90, 36.90, 110, 72,
  'Fatigue en diminution',
  'Evolution favorable' ),

( 25, 14, 5, '2026-08-11', 54.10, 36.60, 112, 72,
  'Visite de controle',
  'Etat general satisfaisant' ),

( 26, 14, 6, '2026-11-11', 54.00, 36.70, 110, 70,
  'Consultation periodique',
  'Etat general stable' ),

( 27, 15, 7, '2026-03-09', 82.40, 36.80, 132, 86,
  'Douleurs au niveau du dos',
  'Lombalgie a evaluer' ),

( 28, 15, 8, '2026-06-09', 82.00, 36.70, 130, 84,
  'Persistance legere des douleurs',
  'Amelioration partielle' ),

( 29, 15, 9, '2026-09-09', 81.80, 36.60, 128, 82,
  'Controle apres suivi',
  'Evolution favorable' ),

( 30, 15, 10, '2026-12-08', 81.90, 36.80, 126, 80,
  'Consultation periodique',
  'Etat general stable' ),


-- ==================================================
-- PATIENTS 16, 17 ET 18 : 5 CONSULTATIONS CHACUN
-- ==================================================

( 1, 1, 1, '2026-01-07', 61.20, 37.00, 118, 76,
  'Fatigue et maux de tete',
  'Fatigue a evaluer' ),

( 2, 2, 2, '2026-03-07', 61.50, 36.80, 116, 74,
  'Fatigue moins importante',
  'Evolution favorable' ),

( 3, 3, 3, '2026-05-07', 61.70, 36.70, 118, 76,
  'Consultation de controle',
  'Etat general stable' ),

( 4, 16, 4, '2026-07-07', 61.80, 36.60, 117, 75,
  'Visite de suivi',
  'Etat general satisfaisant' ),

( 5, 16, 5, '2026-09-07', 62.00, 36.70, 116, 74,
  'Controle periodique',
  'Etat general stable' ),

( 6, 17, 6, '2026-02-16', 57.30, 37.60, 112, 72,
  'Toux et irritation de la gorge',
  'Infection respiratoire a evaluer' ),

( 7, 17, 7, '2026-04-16', 57.50, 37.00, 114, 74,
  'Toux en diminution',
  'Evolution favorable' ),

( 8, 17, 8, '2026-06-16', 57.70, 36.70, 115, 74,
  'Controle de suivi',
  'Amelioration clinique' ),

( 9, 17, 9, '2026-08-16', 57.80, 36.60, 114, 72,
  'Visite periodique',
  'Etat general stable' ),

( 10, 17, 10, '2026-10-16', 58.00, 36.70, 112, 72,
  'Consultation de controle',
  'Etat general satisfaisant' ),

( 11, 18, 1, '2026-03-13', 69.40, 38.00, 124, 80,
  'Fievre et douleurs musculaires',
  'Syndrome febrile a evaluer' ),

( 12, 18, 2, '2026-05-13', 69.10, 37.00, 122, 78,
  'Fievre en diminution',
  'Evolution favorable' ),

( 13, 18, 3, '2026-07-13', 69.30, 36.70, 120, 78,
  'Controle apres traitement',
  'Amelioration clinique' ),

( 14, 18, 4, '2026-09-13', 69.50, 36.60, 118, 76,
  'Consultation de suivi',
  'Etat general stable' ),

( 15, 18, 5, '2026-11-13', 69.60, 36.70, 120, 76,
  'Consultation periodique',
  'Etat general satisfaisant' ),


-- ==================================================
-- PATIENTS 19, 20 ET 21 : 6 CONSULTATIONS CHACUN
-- ==================================================

( 16, 19, 6, '2026-01-05', 78.50, 37.20, 134, 86,
  'Fatigue et douleurs articulaires',
  'Douleurs articulaires a evaluer' ),

( 17, 19, 7, '2026-03-05', 78.30, 36.90, 132, 84,
  'Douleurs moins importantes',
  'Amelioration partielle' ),

( 18, 19, 8, '2026-05-05', 78.10, 36.70, 130, 84,
  'Consultation de controle',
  'Evolution favorable' ),

( 19, 19, 9, '2026-07-05', 78.00, 36.60, 128, 82,
  'Suivi periodique',
  'Etat general stable' ),

( 20, 19, 10, '2026-09-05', 78.20, 36.70, 126, 82,
  'Controle de suivi',
  'Etat general satisfaisant' ),

( 21, 19, 1, '2026-11-05', 78.40, 36.60, 126, 80,
  'Consultation periodique',
  'Etat general stable' ),

( 22, 20, 2, '2026-02-04', 66.20, 37.80, 118, 76,
  'Toux et fievre moderee',
  'Infection respiratoire probable' ),

( 23, 20, 3, '2026-04-04', 66.40, 36.90, 120, 78,
  'Toux moins frequente',
  'Evolution favorable' ),

( 24, 20, 4, '2026-06-04', 66.50, 36.70, 118, 76,
  'Controle de suivi',
  'Amelioration clinique' ),

( 25, 20, 5, '2026-08-04', 66.70, 36.60, 116, 74,
  'Visite periodique',
  'Etat general stable' ),

( 26, 20, 6, '2026-10-04', 66.90, 36.70, 118, 76,
  'Consultation de controle',
  'Etat general satisfaisant' ),

( 27, 20, 7, '2026-12-01', 67.00, 36.60, 116, 74,
  'Suivi periodique',
  'Etat general stable' ),

( 28, 21, 8, '2026-03-02', 73.50, 37.10, 128, 82,
  'Maux de tete et fatigue',
  'Cephalee a evaluer' ),

( 29, 21, 9, '2026-05-02', 73.30, 36.80, 126, 80,
  'Maux de tete moins frequents',
  'Evolution favorable' ),

( 30, 21, 10, '2026-07-02', 73.20, 36.70, 124, 80,
  'Consultation de suivi',
  'Amelioration clinique' ),

( 1, 21, 1, '2026-09-02', 73.40, 36.60, 122, 78,
  'Controle periodique',
  'Etat general stable' ),

( 2, 21, 2, '2026-11-02', 73.50, 36.70, 124, 80,
  'Visite de suivi',
  'Etat general satisfaisant' ),

( 3, 21, 3, '2026-12-05', 73.60, 36.60, 122, 78,
  'Consultation periodique',
  'Etat general stable' ),


-- ==================================================
-- PATIENTS 22, 23 ET 24 : 7 CONSULTATIONS CHACUN
-- ==================================================

( 4, 22, 4, '2026-01-03', 64.50, 37.30, 120, 78,
  'Douleurs abdominales legeres',
  'Troubles digestifs a evaluer' ),

( 5, 22, 5, '2026-02-03', 64.40, 37.00, 118, 76,
  'Douleurs moins frequentes',
  'Evolution favorable' ),

( 6, 22, 6, '2026-03-03', 64.30, 36.80, 120, 78,
  'Consultation de suivi',
  'Amelioration clinique' ),

( 7, 22, 7, '2026-04-03', 64.50, 36.70, 118, 76,
  'Controle periodique',
  'Etat general stable' ),

( 8, 22, 8, '2026-05-03', 64.60, 36.60, 116, 74,
  'Visite de suivi',
  'Etat general satisfaisant' ),

( 9, 22, 9, '2026-06-03', 64.70, 36.70, 118, 76,
  'Consultation de controle',
  'Etat general stable' ),

( 10, 22, 10, '2026-07-03', 64.80, 36.60, 116, 74,
  'Suivi periodique',
  'Etat general satisfaisant' ),

( 11, 23, 1, '2026-02-06', 59.40, 38.10, 112, 72,
  'Fievre et toux',
  'Syndrome infectieux a evaluer' ),

( 12, 23, 2, '2026-03-06', 59.20, 37.20, 114, 74,
  'Fievre en diminution',
  'Evolution favorable' ),

( 13, 23, 3, '2026-04-06', 59.30, 36.90, 112, 72,
  'Toux moins frequente',
  'Amelioration clinique' ),

( 14, 23, 4, '2026-05-06', 59.50, 36.70, 114, 74,
  'Controle de suivi',
  'Etat general stable' ),

( 15, 23, 5, '2026-06-06', 59.60, 36.60, 116, 74,
  'Consultation periodique',
  'Etat general satisfaisant' ),

( 16, 23, 6, '2026-07-06', 59.70, 36.70, 114, 72,
  'Visite de controle',
  'Etat general stable' ),

( 17, 23, 7, '2026-08-06', 59.80, 36.60, 112, 72,
  'Suivi periodique',
  'Etat general satisfaisant' ),

( 18, 24, 8, '2026-03-01', 71.20, 37.40, 126, 82,
  'Douleurs musculaires et fatigue',
  'Fatigue a evaluer' ),

( 19, 24, 9, '2026-04-01', 71.00, 37.00, 124, 80,
  'Douleurs musculaires moins importantes',
  'Evolution favorable' ),

( 20, 24, 10, '2026-05-01', 71.10, 36.80, 122, 80,
  'Consultation de suivi',
  'Amelioration clinique' ),

( 21, 24, 1, '2026-06-01', 71.30, 36.70, 124, 80,
  'Controle periodique',
  'Etat general stable' ),

( 22, 24, 2, '2026-07-01', 71.40, 36.60, 122, 78,
  'Visite de suivi',
  'Etat general satisfaisant' ),

( 23, 24, 3, '2026-08-01', 71.50, 36.70, 120, 78,
  'Consultation de controle',
  'Etat general stable' ),

( 24, 24, 4, '2026-09-01', 71.60, 36.60, 120, 76,
  'Suivi periodique',
  'Etat general satisfaisant' ) ;











