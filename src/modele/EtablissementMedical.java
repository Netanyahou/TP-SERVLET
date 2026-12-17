








            // La classe EtablissementMedical qui sert a representer un Etablissement .


        


package modele ;

import util.* ;
import java.sql.* ;
import java.util.Vector ;




public class EtablissementMedical {



    // Les ATTRIBUTS :

        private int id ;
        private String libelle ;


    // Les GETTERS :

        public int getId () {
            return this.id ;
        }

        public String getLibelle () {
            return this.libelle ;
        }


    // Les SETTERS :

        public void setId ( int i ) throws Exception {
            if ( i < 0 ) {
                throw new Exception ( "Erreur ! L'id ne peut pas etre negatif !" ) ;
            }
            this.id = i ;
        }

        public void setLibelle ( String libelle ) throws Exception {
            if ( libelle == null || libelle.trim ().isEmpty () ) {
                throw new Exception ( "Erreur ! Le libelle ne peut pas etre vide ou null !" ) ;
            }
            this.libelle = libelle.trim () ;
        }


    // Les CONSTRUCTEURS :

        public EtablissementMedical () {
            // Vide .
        }

        public EtablissementMedical ( int i , String libe ) throws Exception {
            try {
                this.setId ( i ) ;
                this.setLibelle ( libe ) ;
            }
            catch ( Exception e ) {
                throw e ;
            }
        }

        public EtablissementMedical ( int i ) throws Exception {
            try {
                this.setId ( i ) ;
            }
            catch ( Exception e ) {
                throw e ;
            }
        }


    // Les METHODES :

    public Vector<EtablissementMedical> findAll () throws Exception {
        Vector all = new Vector<>() ;
        String sql = "SELECT * FROM Etablissement_Medical ORDER BY id" ;
        Connection conn = null ;
        PreparedStatement pstmt = null ;
        ResultSet rs = null ;
        try {
            conn = UtilDb.getConn () ;
            pstmt = conn.prepareStatement ( sql ) ;
            rs = pstmt.executeQuery () ;
            while ( rs.next () ) {
                EtablissementMedical un = new EtablissementMedical ( rs.getInt ( "id" ) , rs.getString ( "libelle" ) ) ;
                all.add ( un ) ;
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
        return all ;
    }

        









}