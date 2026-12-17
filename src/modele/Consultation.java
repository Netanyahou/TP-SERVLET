








            // La classe Consultation qui sert a representer les objets Consultation.





package modele ;

import util.* ;
import java.sql.* ;
import java.util.Date ;
import java.util.Vector ;




public class Consultation {



    // Les ATTRIBUTS :

        private int id ;
        private Medecin medecin ;
        private Patient patient ;
        private EtablissementMedical etablissementMedical ;
        private Date dateConsultation ;
        private double poids ;
        private double temperature ;
        private int systolique ;
        private int diastolique ;
        private String symptomes ;
        private String diagnostique ;


    // Les GETTERS :

        public int getId () {
            return this.id ;
        }

        public Medecin getMedecin () {
            return this.medecin ;
        }

        public Patient getPatient () {
            return this.patient ;
        }

        public EtablissementMedical getEtablissementMedical () {
            return this.etablissementMedical ;
        }

        public Date getDateConsultation () {
            return this.dateConsultation ;
        }

        public double getPoids () {
            return this.poids ;
        }

        public double getTemperature () {
            return this.temperature ;
        }

        public int getSystolique () {
            return this.systolique ;
        }

        public int getDiastolique () {
            return this.diastolique ;
        }

        public String getSymptomes () {
            return this.symptomes ;
        }

        public String getDiagnostique () {
            return this.diagnostique ;
        }


    // Les SETTERS :

        public void setId ( int id ) {
            this.id = id ;
        }

        public void setMedecin ( Medecin medecin ) {
            if ( medecin == null ) {
                throw new IllegalArgumentException ( "Le medecin ne peut pas etre null !" ) ;
            }
            this.medecin = medecin ;
        }

        public void setPatient ( Patient patient ) {
            if ( patient == null ) {
                throw new IllegalArgumentException ( "Le patient ne peut pas etre null !" ) ;
            }
            this.patient = patient ;
        }

        public void setEtablissementMedical ( EtablissementMedical etablissementMedical ) {
            if ( etablissementMedical == null ) {
                throw new IllegalArgumentException ( "L'etablissement medical ne peut pas etre null !" ) ;
            }
            this.etablissementMedical = etablissementMedical ;
        }

        public void setDateConsultation ( Date dateConsultation ) {
            if ( dateConsultation == null ) {
                throw new IllegalArgumentException ( "La date de consultation ne peut pas etre null !" ) ;
            }
            this.dateConsultation = dateConsultation ;
        }

        public void setPoids ( double poids ) {
            this.poids = poids ;
        }

        public void setTemperature ( double temperature ) {
            this.temperature = temperature ;
        }

        public void setSystolique ( int systolique ) {
            this.systolique = systolique ;
        }

        public void setDiastolique ( int diastolique ) {
            this.diastolique = diastolique ;
        }

        public void setSymptomes ( String symptomes ) {
            if ( symptomes == null ) {
                throw new IllegalArgumentException ( "Les symptomes ne peuvent pas etre null !" ) ;
            }
            this.symptomes = symptomes ;
        }

        public void setDiagnostique ( String diagnostique ) {
            if ( diagnostique == null ) {
                throw new IllegalArgumentException ( "Le diagnostique ne peut pas etre null !" ) ;
            }
            this.diagnostique = diagnostique ;
        }


    // Les CONSTRUCTEURS :

        public Consultation () {
            // Vide .
        }

        public Consultation ( int id, Medecin medecin, Patient patient, EtablissementMedical etablissementMedical, Date dateConsultation, double poids, double temperature, int systolique, int diastolique, String symptomes, String diagnostique ) {
            this.setId ( id ) ;
            this.setMedecin ( medecin ) ;
            this.setPatient ( patient ) ;
            this.setEtablissementMedical ( etablissementMedical ) ;
            this.setDateConsultation ( dateConsultation ) ;
            this.poids = poids ;
            this.temperature = temperature ;
            this.systolique = systolique ;
            this.diastolique = diastolique ;
            this.setSymptomes ( symptomes ) ;
            this.setDiagnostique ( diagnostique ) ;
        }        
        
        public Consultation ( Medecin medecin, Patient patient, EtablissementMedical etablissementMedical, Date dateConsultation, double poids, double temperature, int systolique, int diastolique, String symptomes, String diagnostique ) {
            this.setMedecin ( medecin ) ;
            this.setPatient ( patient ) ;
            this.setEtablissementMedical ( etablissementMedical ) ;
            this.setDateConsultation ( dateConsultation ) ;
            this.poids = poids ;
            this.temperature = temperature ;
            this.systolique = systolique ;
            this.diastolique = diastolique ;
            this.setSymptomes ( symptomes ) ;
            this.setDiagnostique ( diagnostique ) ;
        }


    // Les METHODES :

        public void save () throws Exception {
            String sql = "INSERT INTO Consultation ( " + 
                " id_medecin , " + 
                " id_patient , " +  
                " id_etablissement_medical , " +  
                " dateConsultation , " +  
                " poids , " +  
                " temperature , " +  
                " systolique , " +  
                " diastolique , " +  
                " symptomes , " +  
                " diagnostique ) VALUES ( ? , ? , ? , ? , ? , ? , ? , ? , ? , ? ) " ;
            Connection conn = null ;
            PreparedStatement pstmt = null ;
            ResultSet rs = null ;
            try {
                conn = UtilDb.getConn () ;
                conn.setAutoCommit ( false ) ;
                pstmt = conn.prepareStatement ( sql , Statement.RETURN_GENERATED_KEYS ) ;
                pstmt.setInt ( 1 , this.getMedecin ().getId () ) ;
                pstmt.setInt ( 2 , this.getPatient ().getId () ) ;
                pstmt.setInt ( 3 , this.getEtablissementMedical ().getId () ) ;
                pstmt.setDate ( 4 , new java.sql.Date ( this.getDateConsultation ().getTime () ) ) ;
                pstmt.setDouble ( 5 , this.getPoids () ) ;
                pstmt.setDouble ( 6 , this.getTemperature () ) ;
                pstmt.setInt ( 7 , this.getSystolique () ) ;
                pstmt.setInt ( 8 , this.getDiastolique () ) ;
                pstmt.setString ( 9 , this.getSymptomes () ) ;
                pstmt.setString ( 10 , this.getDiagnostique () ) ;
                pstmt.executeUpdate () ;
                rs = pstmt.getGeneratedKeys () ;
                if ( rs.next () ) {
                    this.id = rs.getInt ( 1 ) ;
                }
                else {
                    throw new Exception ( "Impossible de recuperer l'identifiant de la specialite !" ) ;
                }
                conn.commit () ;
            }
            catch ( Exception e ) {
                if ( conn != null ) {
                    try {
                        conn.rollback () ;
                    }
                    catch ( SQLException erreur ) {
                        e.addSuppressed ( erreur ) ;
                    }
                }
                throw new Exception ( "Erreur lors de l'enregistrement de la specialite : " + e.getMessage () , e ) ;
            }
            finally {
                if ( rs != null ) {
                    try {
                        rs.close () ;
                    }
                    catch ( SQLException e ) {
                        e.printStackTrace () ;
                    }
                }
                if ( pstmt != null ) {
                    try {
                        pstmt.close () ;
                    }
                    catch ( SQLException e ) {
                        e.printStackTrace () ;
                    }
                }
                if ( conn != null ) {
                    try {
                        conn.close () ;
                    }
                    catch ( SQLException e ) {
                        e.printStackTrace () ;
                    }
                }
            }
        }

        // public Vector<Consultation> findAll () throws Exception {
        //     Vector<Consultation> liste = new Vector<>() ;
        //     String sql = "SELECT * FROM Consultation WHERE 1=1 " ;
        //     Class.forName ( "com.mysql.cj.jdbc.Driver" );
        //     try (
        //         Connection conn = UtilDb.getConn ();
        //         PreparedStatement pstmt = conn.prepareStatement ( sql );
        //         ResultSet rs = pstmt.executeQuery ()
        //     ) {
        //         while ( rs.next () ) {
        //             liste.add (
        //                 new Consultation ( 
        //                     rs.getInt ( "id" ) , 
        //                     new Medecin ( rs.getInt ( "id_medecin" ) ) ,  
        //                     new Patient ( rs.getInt ( "id_patient" ) ) , 
        //                     new EtablissementMedical ( rs.getInt ( "id_etablissement_medical" ) ) , 
        //                     rs.getDate ( "dateConsultation" ) ,  
        //                     rs.getDouble ( "poids" ) , 
        //                     rs.getDouble ( "temperature" ) ,
        //                     rs.getInt ( "systolique" ) , 
        //                     rs.getInt ( "diastolique" ) , 
        //                     rs.getString ( "symptomes" ) , 
        //                     rs.getString ( "diagnostique" )  
        //                 )
        //             ) ;
        //         }
        //     }
        //     catch ( Exception e ) {
        //         throw new Exception (
        //             "Erreur lors de la recuperation des Consultation : " + e.getMessage (), e
        //         );
        //     }
        //     return liste ; 
        // }

        public Consultation find () throws Exception {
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
                        " JOIN Etablissement_Medical e ON c.id_etablissement_medical = e.id " + 
                        " WHERE c.id = " + this.getId () ;
            Class.forName ( "com.mysql.cj.jdbc.Driver" );
            try (
                Connection conn = UtilDb.getConn ();
                PreparedStatement pstmt = conn.prepareStatement ( sql );
                ResultSet rs = pstmt.executeQuery ()
            ) {
                while ( rs.next () ) {
                    return (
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
                throw new Exception ( "Erreur lors de la recuperation des medecins : " + e.getMessage (), e ) ;
            }
            return new Consultation () ;
        }


        public Vector<Consultation> findByPatient1 () throws Exception {
            Vector<Consultation> liste = new Vector<>() ;
            String sql = "SELECT * FROM Consultation WHERE id_patient = " + this.getPatient ().getId () ;
            Class.forName ( "com.mysql.cj.jdbc.Driver" ) ;
            try (
                Connection conn = UtilDb.getConn ();
                PreparedStatement pstmt = conn.prepareStatement ( sql );
                ResultSet rs = pstmt.executeQuery ()
            ) {
                while ( rs.next () ) {
                    liste.add (
                        new Consultation ( 
                            rs.getInt ( "id" ) , 
                            new Medecin ( rs.getInt ( "id_medecin" ) ) ,  
                            new Patient ( rs.getInt ( "id_patient" ) ) , 
                            new EtablissementMedical ( rs.getInt ( "id_etablissement_medical" ) ) , 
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

        public void findByPatient () throws Exception {
            this.getPatient ().setConsultations ( this.findByPatient1 () ) ;
        }




        public void delete () throws Exception {
            if ( this.getId () <= 0 ) {
                throw new IllegalStateException ( "L'identifiant de la consultation doit etre strictement positif pour effectuer une suppression." );
            }
            String sql = "DELETE FROM Consultation WHERE id = ?";
            Class.forName ( "com.mysql.cj.jdbc.Driver" );
            try ( Connection conn = UtilDb.getConn () ) {
                conn.setAutoCommit ( false );
                try {
                    int lignesSupprimees;
                    try ( PreparedStatement pstmt = conn.prepareStatement ( sql ) ) {
                        pstmt.setInt ( 1, this.getId () );
                        lignesSupprimees = pstmt.executeUpdate ();
                    }
                    if ( lignesSupprimees == 0 ) {
                        throw new SQLException ( "Aucune consultation trouvee avec cet identifiant." );
                    }
                    if ( lignesSupprimees > 1 ) {
                        throw new SQLException ( "La suppression a affecte plusieurs consultations pour un seul identifiant." );
                    }
                    conn.commit ();
                }
                catch ( Exception e ) {
                    try {
                        conn.rollback ();
                    }
                    catch ( SQLException rollbackException ) {
                        e.addSuppressed ( rollbackException );
                    }
                    throw e;
                }
            }
        }



}