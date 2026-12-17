package modele ;

import java.sql.Connection ;
import java.sql.PreparedStatement ;
import java.sql.ResultSet ;
import java.sql.Statement ;
import java.sql.SQLException ;
import java.util.Vector ;
import util.UtilDb ;

public class Specialite {
    private int id ;
    private String libelle ;

    public int getId () {
        return this.id ;
    }
    public String getLibelle () {
        return this.libelle ;
    }

    public void setId ( int id ) throws Exception {
        if ( id < 0 ) {
            throw new Exception ( "Erreur ! L'id ne peut pas etre negatif !" ) ;
        }
        this.id = id ;
    }
    public void setLibelle ( String libelle ) throws Exception {
        if ( libelle == null || libelle.trim ().isEmpty () ) {
            throw new Exception ( "Erreur ! Le libelle ne peut pas etre vide ou null !" ) ;
        }
        this.libelle = libelle.trim () ;
    }

    public Specialite () {

    }
    public Specialite ( int id ) throws Exception {
        this () ;
        this.setId ( id ) ;
    }
    public Specialite ( int id , String libelle ) throws Exception {
        this () ;
        this.setId ( id ) ;
        this.setLibelle ( libelle ) ;
    }

    public void save () throws Exception {
        String sql = "INSERT INTO Specialite ( libelle ) VALUES (?)" ;
        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;
        try {
            conn = UtilDb.getConn () ;
            conn.setAutoCommit ( false ) ;
            pstmt = conn.prepareStatement ( sql , Statement.RETURN_GENERATED_KEYS ) ;
            pstmt.setString ( 1 , this.getLibelle () ) ;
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

        public void saveMedecinSpecialite ( int idMedecin , int idSpecialite , Connection conn ) throws Exception {
            String sqlSpecialite = "INSERT INTO Medecin_Specialite ( id_medecin, id_specialite ) VALUES (?, ?)" ;
            try (
                PreparedStatement pstmt = conn.prepareStatement ( sqlSpecialite ) ;
            ) {
                pstmt.setInt ( 1, idMedecin ) ;
                pstmt.setInt ( 2, idSpecialite ) ;
                pstmt.executeUpdate () ;
            }
            catch ( Exception e ) {
                throw e ;
            }
        }

    public Specialite getUnSpecialiste ( ResultSet rs ) throws Exception {
        int id = rs.getInt ( "id" ) ;
        String libelle = rs.getString ( "libelle" ) ;
        return new Specialite ( id , libelle ) ;
    }

    public Vector<Specialite> getAll () throws Exception {
        Vector<Specialite> specialites = new Vector<Specialite> () ;
        String sql = "SELECT id, libelle FROM Specialite ORDER BY id" ;
        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;
        try {
            conn = UtilDb.getConn () ;
            pstmt = conn.prepareStatement ( sql ) ;
            rs = pstmt.executeQuery () ;
            while ( rs.next () ) {
                Specialite specialite = getUnSpecialiste ( rs ) ;
                specialites.add ( specialite ) ;
            }
        }
        catch ( Exception e ) {
            throw new Exception ( "Erreur lors de la recuperation des specialites : " + e.getMessage () , e ) ;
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
        return specialites ;
    }

    public Specialite getById () throws Exception {
        int id = this.getId () ;
        String sql = "SELECT id, libelle FROM Specialite WHERE id = ?" ;
        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;
        Specialite specialite = null ;
        try {
            conn = UtilDb.getConn () ;
            pstmt = conn.prepareStatement ( sql ) ;
            pstmt.setInt ( 1 , id ) ;
            rs = pstmt.executeQuery () ;
            if ( rs.next () ) {
                specialite = getUnSpecialiste ( rs ) ;
            }
        }
        catch ( Exception e ) {
            throw new Exception ( "Erreur lors de la recherche de la specialite : " + e.getMessage () , e ) ;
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
        return specialite ;
    }

    public void afficher () {
        System.out.println ( "-------------------------------------------" ) ;
        System.out.println ( "            Affichage de l'objet Specialite " ) ;
        System.out.println ( "-------------------------------------------" ) ;
        System.out.println ( "         -> Id : " + this.getId () ) ;
        System.out.println ( "         -> Libelle : " + this.getLibelle () ) ;
        System.out.println ( "-------------------------------------------" ) ;
    }

    public String toString () {
        return "Specialite {" +
                "id = " + this.id +
                ", libelle = '" + this.libelle + '\'' +
                '}' ;
    }
}
