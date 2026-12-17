package modele;

import java.util.Date;
import java.util.Vector;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.UtilDb;

public class Patient {

    private int id;
    private String nom;
    private String prenom;
    private Date dateNaissance;
    private String lieuNaissance;
    private Character genre;
    private Long numTel;
    private Long cin;
    private String adresse;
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

    public int getId () {
        return this.id;
    }

    public void setId ( int id ) {
        if ( id < 0 ) {
            throw new IllegalArgumentException ( "L'identifiant ne peut pas etre negatif." );
        }
        this.id = id;
    }

    public String getNom () {
        return this.nom;
    }

    public void setNom ( String nom ) {
        if ( nom == null || nom.trim ().isEmpty () ) {
            throw new IllegalArgumentException ( "Le nom ne peut pas etre vide." );
        }
        this.nom = nom.trim ();
    }

    public String getPrenom () {
        return this.prenom;
    }

    public void setPrenom ( String prenom ) {
        if ( prenom == null || prenom.trim ().isEmpty () ) {
            throw new IllegalArgumentException ( "Le prenom ne peut pas etre vide." );
        }
        this.prenom = prenom.trim ();
    }

    public Date getDateNaissance () {
        return this.dateNaissance == null ? null : new Date ( this.dateNaissance.getTime () );
    }

    public void setDateNaissance ( Date dateNaissance ) {
        if ( dateNaissance == null ) {
            throw new IllegalArgumentException ( "La date de naissance est obligatoire." );
        }
        if ( dateNaissance.after ( new Date () ) ) {
            throw new IllegalArgumentException ( "La date de naissance ne peut pas etre dans le futur." );
        }
        this.dateNaissance = new Date ( dateNaissance.getTime () );
    }

    public String getLieuNaissance () {
        return this.lieuNaissance;
    }

    public void setLieuNaissance ( String lieuNaissance ) {
        if ( lieuNaissance == null || lieuNaissance.trim ().isEmpty () ) {
            throw new IllegalArgumentException ( "Le lieu de naissance ne peut pas etre vide." );
        }
        this.lieuNaissance = lieuNaissance.trim ();
    }

    public Character getGenre () {
        return this.genre;
    }

    public void setGenre ( Character genre ) {
        if ( genre == null || !Character.isLetter ( genre ) ) {
            throw new IllegalArgumentException ( "Le genre doit etre represente par un caractere alphabetique." );
        }
        this.genre = Character.toUpperCase ( genre );
    }

    public Long getNumTel () {
        return this.numTel;
    }

    public void setNumTel ( Long numTel ) {
        this.numTel = numTel;
    }

    public Long getCin () {
        return this.cin;
    }

    public void setCin ( Long cin ) {
        this.cin = cin;
    }

    public String getAdresse () {
        return this.adresse;
    }

    public void setAdresse ( String adresse ) {
        if ( adresse == null || adresse.trim ().isEmpty () ) {
            throw new IllegalArgumentException ( "L'adresse ne peut pas etre vide." );
        }
        this.adresse = adresse.trim ();
    }


    public Patient () {
        this.consultations = new Vector () ;
    }

    public Patient ( int i ) {
        this.consultations = new Vector () ;
        this.setId ( i ) ;
    }

    public Patient ( String nom, String prenom, Date dateNaissance, String lieuNaissance, Character genre, Long numTel, Long cin, String adresse ) {
        this.consultations = new Vector () ;
        this.setNom ( nom );
        this.setPrenom ( prenom );
        this.setDateNaissance ( dateNaissance );
        this.setLieuNaissance ( lieuNaissance );
        this.setGenre ( genre );
        this.setNumTel ( numTel );
        this.setCin ( cin );
        this.setAdresse ( adresse );
    }

    public Patient ( int id, String nom, String prenom, Date dateNaissance, String lieuNaissance, Character genre, Long numTel, Long cin, String adresse ) {
        this.consultations = new Vector () ;
        this.setId ( id );
        this.setNom ( nom );
        this.setPrenom ( prenom );
        this.setDateNaissance ( dateNaissance );
        this.setLieuNaissance ( lieuNaissance );
        this.setGenre ( genre );
        this.setNumTel ( numTel );
        this.setCin ( cin );
        this.setAdresse ( adresse );
    }


    private static String formaterDateSql ( Date date ) {
        SimpleDateFormat format = new SimpleDateFormat ( "yyyy-MM-dd" );
        format.setLenient ( false );
        return format.format ( date );
    }

    private static Date convertirDateSql ( String valeur ) throws ParseException {
        SimpleDateFormat format = new SimpleDateFormat ( "yyyy-MM-dd" ) ;
        format.setLenient ( false ) ;

        ParsePosition position = new ParsePosition ( 0 ) ;
        Date date = format.parse ( valeur, position ) ;

        if ( date == null || position.getIndex () != valeur.length () ) {
            throw new ParseException ( "Date SQL invalide : " + valeur, position.getErrorIndex () ) ;
        }

        return date ;
    }


    public void save () throws Exception {

        String sql = "INSERT INTO Patient ( nom, prenom, naissanceDate, lieuNaissance, genre, numTel, cin, adresse) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        Class.forName ( "com.mysql.cj.jdbc.Driver" );

        if ( this.getDateNaissance () == null || this.getNom () == null || this.getPrenom () == null || this.getLieuNaissance () == null || this.getGenre () == null || this.getAdresse () == null ) {
            throw new IllegalStateException ( "Les informations obligatoires du patient sont incompletes." );
        }

        try ( Connection conn = UtilDb.getConn () ) {
            conn.setAutoCommit ( false );

            try ( PreparedStatement pstmt = conn.prepareStatement ( sql ) ) {
                pstmt.setString ( 1, this.getNom () );
                pstmt.setString ( 2, this.getPrenom () );
                pstmt.setString ( 3, formaterDateSql ( this.getDateNaissance () ) );
                pstmt.setString ( 4, this.getLieuNaissance () );
                pstmt.setString ( 5, String.valueOf ( this.getGenre () ) );
                pstmt.setObject(6, this.getNumTel());
                pstmt.setObject(7, this.getCin());
                pstmt.setString ( 8, this.getAdresse () );

                pstmt.executeUpdate ();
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


    public static Vector<Patient> getAll () throws Exception {

        Vector<Patient> patients = new Vector<Patient> ();

        String sql = "SELECT id, nom, prenom, naissanceDate, lieuNaissance, genre, numTel, cin, adresse FROM Patient ORDER BY id";

        Class.forName ( "com.mysql.cj.jdbc.Driver" );

        try (
            Connection conn = UtilDb.getConn ();
            PreparedStatement pstmt = conn.prepareStatement ( sql );
            ResultSet rs = pstmt.executeQuery ()
        ) {
            while ( rs.next () ) {

                String dateSql = rs.getString ( "naissanceDate" );
                Date dateNaissance;
                if ( dateSql == null ) {
                    dateNaissance = null;
                }
                else {
                    dateNaissance = convertirDateSql ( dateSql );
                }

                long telephoneLu = rs.getLong ( "numTel" );
                Long telephone;
                if ( rs.wasNull () ) {
                    telephone = null;
                }
                else {
                    telephone = Long.valueOf ( telephoneLu );
                }

                long cinLu = rs.getLong ( "cin" );
                Long numeroCin;
                if ( rs.wasNull () ) {
                    numeroCin = null;
                }
                else {
                    numeroCin = Long.valueOf ( cinLu );
                }

                Patient patient = new Patient (
                    rs.getInt ( "id" ),
                    rs.getString ( "nom" ),
                    rs.getString ( "prenom" ),
                    dateNaissance,
                    rs.getString ( "lieuNaissance" ),
                    rs.getString ( "genre" ).charAt ( 0 ),
                    telephone,
                    numeroCin,
                    rs.getString ( "adresse" )
                );

                patients.add ( patient );
            }
        }

        return patients;
    }


    public void getById () throws Exception {

        if ( this.getId () <= 0 ) {
            throw new IllegalStateException ( "L'identifiant du patient doit etre strictement positif." );
        }

        String sql = "SELECT id, nom, prenom, naissanceDate, lieuNaissance, genre, numTel, cin, adresse FROM Patient WHERE id = ?";

        Class.forName ( "com.mysql.cj.jdbc.Driver" );

        try (
            Connection conn = UtilDb.getConn ();
            PreparedStatement pstmt = conn.prepareStatement ( sql )
        ) {
            pstmt.setInt ( 1, this.getId () );

            try ( ResultSet rs = pstmt.executeQuery () ) {

                if ( rs.next () ) {
                    Patient patient = this.getUnPatient ( rs );

                    this.setId ( patient.getId () );
                    this.setNom ( patient.getNom () );
                    this.setPrenom ( patient.getPrenom () );
                    this.setDateNaissance ( patient.getDateNaissance () );
                    this.setLieuNaissance ( patient.getLieuNaissance () );
                    this.setGenre ( patient.getGenre () );
                    this.setNumTel ( patient.getNumTel () );
                    this.setCin ( patient.getCin () );
                    this.setAdresse ( patient.getAdresse () );
                }
                else {
                    throw new SQLException ( "Aucun patient trouve avec l'identifiant " + this.getId () + "." );
                }
            }
        }
    }




    

    public Patient getUnPatient ( ResultSet rs ) throws Exception {

        String genre = rs.getString ( "genre" );

        if ( genre == null || genre.isEmpty () ) {
            throw new SQLException ( "Le genre du patient est invalide." );
        }

        Date dateNaissance = rs.getDate ( "naissanceDate" );

        if ( dateNaissance == null ) {
            throw new SQLException ( "La date de naissance du patient est absente." );
        }

        long telephoneLu = rs.getLong ( "numTel" );
        Long telephone = rs.wasNull () ? null : Long.valueOf ( telephoneLu );

        long cinLu = rs.getLong ( "cin" );
        Long numeroCin = rs.wasNull () ? null : Long.valueOf ( cinLu );

        return new Patient (
            rs.getInt ( "id" ),
            rs.getString ( "nom" ),
            rs.getString ( "prenom" ),
            dateNaissance,
            rs.getString ( "lieuNaissance" ),
            genre.charAt ( 0 ),
            telephone,
            numeroCin,
            rs.getString ( "adresse" )
        );
    }




    public void delete () throws Exception {

        if ( this.getId () <= 0 ) {
            throw new IllegalStateException ( "L'identifiant du patient doit etre strictement positif pour effectuer une suppression." );
        }

        String sql = "DELETE FROM Patient WHERE id = ?";
        String sql2 = "DELETE FROM Consultation WHERE id_patient = ?";

        Class.forName ( "com.mysql.cj.jdbc.Driver" );

        try ( Connection conn = UtilDb.getConn () ) {
            conn.setAutoCommit ( false );
            try {
                int lignesSupprimees ;
                int lignesSupprimees2 ;
                try ( 
                    PreparedStatement pstmt = conn.prepareStatement ( sql ) ;
                    PreparedStatement pstmt2 = conn.prepareStatement ( sql2 ) 
                ) {
                    pstmt.setInt ( 1, this.getId () );
                    pstmt2.setInt ( 1, this.getId () );
                    lignesSupprimees2 = pstmt2.executeUpdate ();
                    lignesSupprimees = pstmt.executeUpdate ();
                }
                if ( lignesSupprimees > 1 ) {
                    throw new SQLException ( "La suppression a affecte plusieurs patients pour un seul identifiant." );
                }
                conn.commit () ;
            }
            catch ( Exception e ) {
                try {
                    conn.rollback () ;
                }
                catch ( SQLException rollbackException ) {
                    e.addSuppressed ( rollbackException ) ;
                }
                throw e ;
            }
        }
    }



























}
