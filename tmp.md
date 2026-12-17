
        public Vector<Consultation> findAll () throws Exception {
            Vector<Consultation> liste = new Vector<>() ;
            String sql =    "SELECT " +
                            " c.id AS id_consultation, " +
                            " c.id_medecin AS id_medecin, " +
                            " m.nom AS nom_medecin, " +
                            " m.prenom AS prenom_medecin, " +
                            " m.naissanceDate AS naissance_medecin, " +
                            " m.lieuNaissance AS lieuNaissance_medecin, " +
                            " m.genre AS genre_medecin, " +
                            " c.id_patient AS id_patient, " +
                            " p.nom AS nom_patient, " +
                            " p.prenom AS prenom_patient, " +
                            " p.naissanceDate AS naissance_patient, " +
                            " p.lieuNaissance AS lieuNaissance_patient, " +
                            " p.genre AS genre_patient, " +
                            " p.numTel AS numTel_patient, " +
                            " p.cin AS cin_patient, " +
                            " p.adresse AS adresse_patient, " +
                            " c.id_etablissement_medical AS id_etablissement_medical, " +
                            " e.libelle AS libelle_etablissement, " +
                            " c.dateConsultation AS dateConsultation, " +
                            " c.poids AS poids, " +
                            " c.temperature AS temperature, " +
                            " c.systolique AS systolique, " +
                            " c.diastolique AS diastolique, " +
                            " c.symptomes AS symptomes, " +
                            " c.diagnostique AS diagnostique " +
                        " FROM Consultation c " +
                        " JOIN Medecin m ON c.id_medecin = m.id " + 
                        " JOIN Patient p ON c.id_patient = p.id " + 
                        " JOIN Etablissement_Medical e ON c.id_etablissement_medical = e.id " ;
            Class.forName ( "com.mysql.cj.jdbc.Driver" ) ;
            try (
                Connection conn = UtilDb.getConn ();
                PreparedStatement pstmt = conn.prepareStatement ( sql );
                ResultSet rs = pstmt.executeQuery ()
            ) {
                while ( rs.next () ) {
                    liste.add (
                        new Consultation ( 
                            rs.getInt ( "id_consultation" ) ,
                            new Medecin (  
                                rs.getInt ( "id_medecin" ) ,
                                rs.getString ( "nom_medecin" ) ,
                                rs.getString ( "prenom_medecin" ) ,
                                rs.getDate ( "naissance_medecin" ) ,
                                rs.getString ( "lieuNaissance_medecin" ) ,
                                rs.getString ( "genre_medecin" ).charAt ( 0 ) ,
                                new Vector<> ()
                            ) ,
                            new Patient (  
                                rs.getInt ( "id_patient" ) ,
                                rs.getString ( "nom_patient" ) ,
                                rs.getString ( "prenom_patient" ) ,
                                rs.getDate ( "naissance_patient" ) ,
                                rs.getString ( "lieuNaissance_patient" ) ,
                                rs.getString ( "genre_patient" ).charAt ( 0 ) ,
                                rs.getLong ( "numTel_patient" ) ,
                                rs.getLong ( "cin_patient" ) ,
                                rs.getString ( "adresse_patient" ) 
                            ) ,
                            new EtablissementMedical (
                                rs.getInt ( "id_etablissement_medical" ) ,
                                rs.getString ( "libelle_etablissement" ) 
                            ) ,
                            rs.getDate ( "dateConsultation" ) ,
                            rs.getDouble ( "poids" ) ,
                            rs.getDouble ( "temperature" ) ,
                            rs.getInt ( "systolique" ) ,
                            rs.getInt ( "diastolique" ) ,
                            rs.getString ( "symptomes" ) ,
                            rs.getString ( "diagnostique" ) 
                        )
                    ) ;
                }
            }
            catch ( Exception e ) {
                throw new Exception (
                    "Erreur lors de la recuperation des Consultation : " + e.getMessage (), e
                );
            }
            return liste ; 
        }


























                    // Gson gson = new GsonBuilder ().setDateFormat ( "yyyy-MM-dd" ).create () ;
