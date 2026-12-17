package util ;
import java.sql.*;
public class UtilDb {

    public static Connection getConn () throws Exception {
        String url = "jdbc:mysql://localhost:3306/MEDICAL";
        String utilisateur = "root" ;
        String motDePasse = ""; 
        return ( DriverManager.getConnection ( url , utilisateur , motDePasse ) ) ;

    }


}
