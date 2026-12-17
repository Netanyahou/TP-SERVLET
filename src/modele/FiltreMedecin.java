package modele;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import util.UtilDb;
import java.sql.* ;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Vector;

public class FiltreMedecin {
    private String nom ;
    private Vector indiceSpecialite ;
    public String getNom () {
        return this.nom ;
    }
    public Vector getIndiceSpecialite () {
        return this.indiceSpecialite ;
    }
    public void setNom ( String n ) {
        this.nom = n ;
    }
    public void setIndiceSpecialite ( Vector i ) {
        this.indiceSpecialite = i ;
    }
    public FiltreMedecin () {
        
    }
    public FiltreMedecin ( String n ) {
        this.setNom(n);
        this.setIndiceSpecialite(null);
    }
    public FiltreMedecin ( Vector i ) {
        this.setNom(null);
        this.setIndiceSpecialite(i);
    }
    public FiltreMedecin ( String n , Vector i ) {
        this.setNom(n);
        this.setIndiceSpecialite(i);
    }











    public Vector<Medecin> findWithFilter ( FiltreMedecin fm ) throws Exception {
        Vector<Medecin> medecin = new Vector<Medecin> ();
        String sql = "SELECT DISTINCT ( m.id ) , m.nom, m.prenom, m.naissanceDate, m.lieuNaissance, m.genre FROM Medecin m LEFT JOIN Medecin_Specialite ms ON m.id = ms.id_medecin  WHERE 1=1 ";
        String sql2 = "SELECT s.id , s.libelle FROM Specialite s JOIN Medecin_Specialite ms ON s.id = ms.id_specialite WHERE ms.id_medecin = ? " ;
        if ( fm.getNom () != null && ! fm.getNom ().isEmpty () ) {
            sql += "AND m.nom LIKE ? ";
        }
        if ( fm.getIndiceSpecialite () != null && fm.getIndiceSpecialite().size () != 0 ) {
            sql += "AND ms.id_specialite IN (";
            for ( int i = 0 ; i < fm.getIndiceSpecialite ().size () ; i ++ ) {
                sql += "?" ;
                if ( i < fm.getIndiceSpecialite ().size () - 1 ) {
                    sql += ", " ;
                }
            }
            sql += ") ";
        }
        sql += "ORDER BY m.id ";
        Class.forName ( "com.mysql.cj.jdbc.Driver" );
        try (
            Connection conn = UtilDb.getConn ();
            PreparedStatement pstmt = conn.prepareStatement ( sql )
        ) {
            int indice = 1 ;
            if ( fm.getNom () != null && ! fm.getNom ().isEmpty () ) {
                pstmt.setString ( indice ++, fm.getNom () );
            }
            if ( fm.getIndiceSpecialite () != null && fm.getIndiceSpecialite().size () != 0  ) {
                for ( int i = 0 ; i < fm.getIndiceSpecialite ().size () ; i ++ ) {
                    pstmt.setInt ( indice ++ , (int) fm.getIndiceSpecialite ().get ( i ) ) ;
                }
            }
            try ( 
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
        }
        return medecin ;
    }








}
