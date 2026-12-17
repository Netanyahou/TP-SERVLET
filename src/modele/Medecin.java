
package modele ;
import java.sql.* ;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date ;
import java.util.Vector ;

import util.UtilDb;

public class Medecin {
    private int id ;
    private String nom ;
    private String prenom ;
    private Date dateNaissance ;
    private String lieuNaissance ;
    private Character genre ;
    private Vector<Specialite> specialite ;
    private Vector<Consultation> consultations ;


    public Vector<Consultation> getConsultations () {
        return this.consultations ;
    }
    public void setConsultations ( Vector<Consultation> c ) {
        if ( c == null ) {
            throw new IllegalArgumentException ( "La liste des consultations ne peut pas etre null." ) ;
        }
        this.consultations = c ;
    }


    // LES GETTERS :
    public int getId () {
        return this.id ;
    }
    public String getNom () {
        return this.nom ;
    }
    public String getPrenom () {
        return this.prenom ;
    }
    public Date getDateNaissance () {
        if ( this.dateNaissance == null ) {
            return null ;
        }
        return new Date ( this.dateNaissance.getTime () ) ;
    }
    public String getLieuNaissance () {
        return this.lieuNaissance ;
    }
    public Character getGenre () {
        return this.genre ;
    }
    public Vector<Specialite> getSpecialite () {
        return this.specialite ;
    }
    // LES SETTERS :
    public void setId ( int id ) throws Exception {
        if ( id < 0 ) {
            throw new Exception ( "L'identifiant du médecin doit être strictement positif." ) ;
        }
        this.id = id ;
    }
    public void setNom ( String nom ) throws Exception {
        if ( nom == null ) {
            throw new Exception ( "Le nom du médecin est obligatoire." ) ;
        }
        this.nom = nom.trim () ;
    }
    public void setPrenom ( String prenom ) throws Exception {
        if ( prenom == null ) {
            throw new Exception ( "Le prénom du médecin est obligatoire." ) ;
        }
        this.prenom = prenom.trim () ;
    }
    public void setDateNaissance ( Date dateNaissance ) throws Exception {
        if ( dateNaissance == null ) {
            throw new Exception ( "La date de naissance est obligatoire." ) ;
        }
        this.dateNaissance = new Date ( dateNaissance.getTime () ) ;
    }
    public void setLieuNaissance ( String lieuNaissance ) throws Exception {
        if ( lieuNaissance == null ) {
            throw new Exception ( "Le lieu de naissance est obligatoire." ) ;
        }
        this.lieuNaissance = lieuNaissance.trim () ;
    }
    public void setGenre ( Character genre ) throws Exception {
        if ( genre == null ) {
            throw new Exception ( "Le genre du médecin est obligatoire." ) ;
        }
        char valeur = Character.toUpperCase ( genre ) ;
        if ( valeur != 'M' && valeur != 'F' ) {
            throw new Exception ( "Le genre doit être M ou F." ) ;
        }
        this.genre = valeur ;
    }
    public void setSpecialite ( Vector<Specialite> spec ) throws Exception {
        this.specialite = spec ;
    }

    public Medecin () {
        this.specialite = new Vector<Specialite> () ;
    }
    public Medecin ( String nom , String prenom , Date dateNaissance , String lieuNaissance , Character genre ) throws Exception {
        this () ;
        this.setId ( 0 ) ;
        this.setNom ( nom ) ;
        this.setPrenom ( prenom ) ;
        this.setDateNaissance ( dateNaissance ) ;
        this.setLieuNaissance ( lieuNaissance ) ;
        this.setGenre ( genre ) ;
    }
    public Medecin ( int id , String nom , String prenom , Date dateNaissance , String lieuNaissance , Character genre ) throws Exception {
        this () ;
        this.setId ( id ) ;
        this.setNom ( nom ) ;
        this.setPrenom ( prenom ) ;
        this.setDateNaissance ( dateNaissance ) ;
        this.setLieuNaissance ( lieuNaissance ) ;
        this.setGenre ( genre ) ;
    }

    public Medecin ( int id ) throws Exception {
        this () ;
        this.setId ( id ) ;
    }
    public Medecin ( int id , String nom , String prenom , Date dateNaissance , String lieuNaissance , Character genre , Vector<Specialite> specialite ) throws Exception {
        this () ;
        this.setId ( id ) ;
        this.setNom ( nom ) ;
        this.setPrenom ( prenom ) ;
        this.setDateNaissance ( dateNaissance ) ;
        this.setLieuNaissance ( lieuNaissance ) ;
        this.setGenre ( genre ) ;
        this.setSpecialite ( specialite ) ;
    }
    public Medecin ( String nom , String prenom , Date dateNaissance , String lieuNaissance , Character genre , Vector<Specialite> specialite ) throws Exception {
        this () ;
        this.setId ( 0 ) ;
        this.setNom ( nom ) ;
        this.setPrenom ( prenom ) ;
        this.setDateNaissance ( dateNaissance ) ;
        this.setLieuNaissance ( lieuNaissance ) ;
        this.setGenre ( genre ) ;
        this.setSpecialite ( specialite ) ;
    }
    public void afficher () {
        System.out.println ( "Identifiant : " + this.id ) ;
        System.out.println ( "Nom : " + this.nom ) ;
        System.out.println ( "Prénom : " + this.prenom ) ;
        System.out.println ( "Date de naissance : " + this.dateNaissance ) ;
        System.out.println ( "Lieu de naissance : " + this.lieuNaissance ) ;
        System.out.println ( "Genre : " + this.genre ) ;
        if ( ! ( specialite == null ) ) {
            System.out.println ( "Spécialités : " ) ;
            for ( Specialite element : this.specialite ) {
                element.afficher () ;
            }
        }
    }











        public void save () throws Exception {
            String sql = "INSERT INTO Medecin ( nom, prenom, naissanceDate, lieuNaissance, genre ) VALUES (?, ?, ?, ?, ?)" ;
            Connection conn = null ;
            PreparedStatement pstmt = null ;
            ResultSet resultat = null ;
            try {
                Class.forName ( "com.mysql.cj.jdbc.Driver" ) ;
                conn = UtilDb.getConn () ;

                conn.setAutoCommit ( false ) ;
                pstmt = conn.prepareStatement ( sql, Statement.RETURN_GENERATED_KEYS ) ;
                pstmt.setString ( 1, this.getNom () ) ;
                pstmt.setString ( 2, this.getPrenom () ) ;
                pstmt.setDate ( 3, new java.sql.Date ( this.getDateNaissance ().getTime () ) ) ;
                pstmt.setString ( 4, this.getLieuNaissance () ) ;
                pstmt.setString ( 5, String.valueOf ( this.getGenre () ) ) ;
                pstmt.executeUpdate () ;
                resultat = pstmt.getGeneratedKeys () ;
                int idMedecin ;
                if ( resultat.next () ) {
                    idMedecin = resultat.getInt ( 1 ) ;
                }
                else {
                    throw new Exception ( "Impossible de recuperer l'identifiant du medecin !" ) ;
                }
                resultat.close () ;
                resultat = null ;
                pstmt.close () ;
                pstmt = null ;

                if ( this.specialite != null ) {
                    for ( int k = 0 ; k < this.specialite.size () ; k ++ ) {
                        Specialite element = ( Specialite ) this.specialite.get ( k ) ;
                        ( new Specialite () ).saveMedecinSpecialite ( idMedecin , element.getId () , conn ) ;
                    }
                }
                conn.commit () ;
                this.setId ( idMedecin ) ;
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
                throw e ;
            }
            finally {
                if ( resultat != null ) {
                    try {
                        resultat.close () ;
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


        // public Vector<Medecin> getAll () throws Exception {
        //     Vector<Medecin> medecin = new Vector<Medecin> ();
        //     String sql = "SELECT id, nom, prenom, naissanceDate, lieuNaissance, genre " + "FROM Medecin ORDER BY id";
        //     Class.forName ( "com.mysql.cj.jdbc.Driver" );
        //     try (
        //         Connection conn = UtilDb.getConn ();
        //         PreparedStatement pstmt = conn.prepareStatement ( sql );
        //         ResultSet rs = pstmt.executeQuery ()
        //     ) {
        //         while ( rs.next () ) {
        //             String genre = rs.getString ( "genre" );
        //             if ( genre == null || genre.length () != 1 ) {
        //                 throw new Exception ( "Le genre du medecin est invalide !" );
        //             }
        //             Medecin m = new Medecin (
        //                 rs.getInt ( "id" ),
        //                 rs.getString ( "nom" ),
        //                 rs.getString ( "prenom" ),
        //                 rs.getDate ( "naissanceDate" ),
        //                 rs.getString ( "lieuNaissance" ),
        //                 genre.charAt ( 0 )
        //             );
        //             medecin.add ( m );
        //         }
        //     }
        //     catch ( Exception e ) {
        //         throw new Exception (
        //             "Erreur lors de la recuperation des medecins : " + e.getMessage (), e
        //         );
        //     }
        //     return medecin;
        // }

        public Vector<Medecin> getAll () throws Exception {
            Vector<Medecin> medecin = new Vector<Medecin> ();
            String sql = "SELECT id, nom, prenom, naissanceDate, lieuNaissance, genre FROM Medecin ORDER BY id";
            String sql2 = "SELECT s.id , s.libelle FROM Specialite s JOIN Medecin_Specialite ms ON s.id = ms.id_specialite WHERE ms.id_medecin = ? " ;
            Class.forName ( "com.mysql.cj.jdbc.Driver" );
            try (
                Connection conn = UtilDb.getConn ();
                PreparedStatement pstmt = conn.prepareStatement ( sql );
                ResultSet rs = pstmt.executeQuery ()
            ) {
                while ( rs.next () ) {
                    int ident = rs.getInt ( "id" ) ;
                    String genre = rs.getString ( "genre" );
                    Medecin m = new Medecin (
                        ident,
                        rs.getString ( "nom" ),
                        rs.getString ( "prenom" ),
                        rs.getDate ( "naissanceDate" ),
                        rs.getString ( "lieuNaissance" ),
                        genre.charAt ( 0 ) 
                    ) ;
                    try (
                        PreparedStatement pstmt2 = conn.prepareStatement ( sql2 )
                    ) {
                        pstmt2.setInt ( 1 , ident );
                        try ( ResultSet rs2 = pstmt2.executeQuery () ) {
                            while ( rs2.next () ) {
                                m.ajouterSpecialite ( new Specialite ( rs2.getInt ( "id" ), rs2.getString ( "libelle" ) ) ) ;
                            }
                        }
                    }
                    catch ( Exception e ) {
                        throw new Exception ( "Erreur lors de la recuperation des specialites des medecins : " + e.getMessage (), e ) ;
                    }
                    medecin.add ( m ) ;
                }
            }
            catch ( Exception e ) {
                throw new Exception ( "Erreur lors de la recuperation des medecins : " + e.getMessage (), e ) ;
            }
            return medecin ;
        }







    //     public static Vector<Medecin> getAll () throws Exception {
    //         Vector<Medecin> medecins = new Vector<Medecin> () ;
    //         String sql = "SELECT " +
    //                     "m.id AS medecin_id, " +
    //                     "m.nom AS medecin_nom, " +
    //                     "m.prenom AS medecin_prenom, " +
    //                     "m.naissanceDate AS medecin_naissance, " +
    //                     "m.lieuNaissance AS medecin_lieu_naissance, " +
    //                     "m.genre AS medecin_genre, " +
    //                     "s.id AS specialite_id, " +
    //                     "s.libelle AS specialite_libelle " +
    //                     "FROM Medecin m " +
    //                     "JOIN Medecin_Specialiste ms ON m.id = ms.id_medecin " +
    //                     "JOIN Specialiste s ON ms.id_specialite = s.id " +
    //                     "ORDER BY m.id, s.id" ;
    //         Connection conn = null ;
    //         PreparedStatement pstmt = null ;
    //         ResultSet rs = null ;
    //         try {
    //             Class.forName ( "com.mysql.cj.jdbc.Driver" ) ;
    //             conn = UtilDb.getConn () ;
    //             pstmt = conn.prepareStatement ( sql ) ;
    //             rs = pstmt.executeQuery () ;
    //             int idMedecinCourant = -1 ;
    //             Vector<Specialite> specialitesCourantes = null ;
    //             while ( rs.next () ) {
    //                 int idMedecin = rs.getInt ( "medecin_id" ) ;
    //                 if ( idMedecin != idMedecinCourant ) {
    //                     idMedecinCourant = idMedecin ;
    //                     specialitesCourantes = new Vector<Specialite> () ;
    //                     String genre = rs.getString ( "medecin_genre" ) ;
    //                     if ( genre == null || genre.isEmpty () ) {
    //                         throw new Exception ( "Le genre du medecin est invalide !" ) ;
    //                     }
    //                     Medecin medecin = new Medecin (
    //                         idMedecin,
    //                         rs.getString ( "medecin_nom" ),
    //                         rs.getString ( "medecin_prenom" ),
    //                         rs.getDate ( "medecin_naissance" ),
    //                         rs.getString ( "medecin_lieu_naissance" ),
    //                         genre.charAt ( 0 ),
    //                         specialitesCourantes
    //                     ) ;
    //                     medecins.add ( medecin ) ;
    //                 }
    //                 int idSpecialite = rs.getInt ( "specialite_id" ) ;
    //                 if ( ! rs.wasNull () ) {
    //                     Specialite specialite = new Specialite (
    //                         idSpecialite,
    //                         rs.getString ( "specialite_libelle" )
    //                     ) ;
    //                     specialitesCourantes.add ( specialite ) ;
    //                 }
    //             }
    //         }
    //         catch ( Exception e ) {
    //             throw new Exception ( "Erreur lors de la recuperation des medecins : " + e.getMessage (), e ) ;
    //         }
    //         finally {
    //             if ( rs != null ) {
    //                 try {
    //                     rs.close () ;
    //                 }
    //                 catch ( SQLException e ) {
    //                     e.printStackTrace () ;
    //                 }
    //             }
    //             if ( pstmt != null ) {
    //                 try {
    //                     pstmt.close () ;
    //                 }
    //                 catch ( SQLException e ) {
    //                     e.printStackTrace () ;
    //                 }
    //             }
    //             if ( conn != null ) {
    //                 try {
    //                     conn.close () ;
    //                 }
    //                 catch ( SQLException e ) {
    //                     e.printStackTrace () ;
    //                 }
    //             }
    //         }
    //         return medecins ;
    //     }




    public void ajouterSpecialite ( Specialite s ) {
        if ( this.specialite == null ) {
            this.specialite = new Vector<>() ;
        }
        this.specialite.add ( s ) ;
    }
    


    @Override
    public String toString () {
        return "Medecin {" +
                "id = " + this.id +
                ", nom = '" + this.nom + '\'' +
                ", prenom = '" + this.prenom + '\'' +
                ", dateNaissance = " + this.dateNaissance +
                ", lieuNaissance = '" + this.lieuNaissance + '\'' +
                ", genre = " + this.genre +
                ", specialite = " + this.specialite +
                '}' ;
    }
}
