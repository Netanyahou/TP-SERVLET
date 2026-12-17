import com.google.gson.Gson;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

import jakarta.servlet.* ;
import jakarta.servlet.http.* ;

import modele.*;


public class MedecinServlet extends HttpServlet {


        public MedecinServlet () {

        }

        @Override
        public void doGet ( HttpServletRequest requette , HttpServletResponse reponse ) throws ServletException , IOException {
            try {
                String action = requette.getParameter ( "action" ) ;
                String page = "" ;
                if ( "S".equals ( action ) ) {
                    page = "/medecin/form.jsp" ;    
                }
                else if ( "F".equals ( action ) ) {
                    String nom = requette.getParameter ( "nom" ) ;
                    String[] valeurs = requette.getParameterValues ( "specialite" ) ;
                    Vector iSpec = null ;
                    if ( valeurs != null ) {
                        iSpec = new Vector<>() ;
                        int taille = valeurs.length ;
                        for ( int i = 0 ; i < taille ; i ++ ) {
                            iSpec.add ( Integer.parseInt ( valeurs[i].trim () ) ) ;
                        }
                    }
                    requette.setAttribute ( "medecins" , ( new FiltreMedecin () ).findWithFilter ( new FiltreMedecin ( nom , iSpec ) ) ) ;
                    page = "/medecin/list.jsp" ;
                }
                else {
                    requette.setAttribute ( "medecins" , ( new FiltreMedecin () ).findWithFilter ( new FiltreMedecin () ) ) ;
                    page = "/medecin/list.jsp" ;
                }
                requette.setAttribute ( "listeSpec" , ( new Specialite () ).getAll () );
                RequestDispatcher dispat = requette.getRequestDispatcher ( page );
                dispat.forward ( requette , reponse );
            }
            catch ( Exception e ) {
                throw new ServletException ( "Erreur lors de la selection du medecin." , e ) ;
            }
        }

        @Override
        public void doPost ( HttpServletRequest requette , HttpServletResponse reponse ) throws ServletException , IOException {
            try {
                String[] valeurs = requette.getParameterValues ( "specialite" ) ;
                int[] specialites ;
                Vector<Specialite> listeSpec = new Vector<>() ;
                if ( valeurs == null ) {
                    specialites = new int[0] ;
                } else {
                    specialites = new int[valeurs.length] ;
                    for ( int i = 0 ; i < valeurs.length ; i ++ ) {
                        specialites[i] = Integer.parseInt ( valeurs[i].trim () ) ;
                        listeSpec.add ( new Specialite ( specialites[i] ) ) ;
                    }
                }
                Medecin medecin = new Medecin (
                    requette.getParameter ( "nom" ),
                    requette.getParameter ( "prenom" ),
                    new SimpleDateFormat ( "yyyy-MM-dd" ).parse ( requette.getParameter ( "dateNaissance" ) ),
                    requette.getParameter ( "lieuNaissance" ),
                    requette.getParameter ( "genre" ).charAt ( 0 ),
                    listeSpec
                ) ;
                medecin.save ();
                reponse.sendRedirect ( requette.getContextPath () + "/medecin" );
            }
            catch ( Exception e ) {
                throw new ServletException ( "Erreur lors de la création du medecin." , e );
            }
        }



}
