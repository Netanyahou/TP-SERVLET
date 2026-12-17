import com.google.gson.Gson;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

import jakarta.servlet.* ;
import jakarta.servlet.http.* ;

import modele.Patient;


public class PatientServlet extends HttpServlet {


    // LES ATTRIBUTS

        private static final String LISTE = "/patient/list.jsp";
        private static final String FICHE = "/patient/fiche.jsp";
        private static final String FORMULAIRE = "/patient/form.jsp";


    // LES CONSTRUCTEURS

        public PatientServlet () {

        }


    // LES METHODES

        @Override
        public void doGet ( HttpServletRequest requette , HttpServletResponse reponse ) throws ServletException , IOException {
            this.configurerCors ( requette , reponse ) ;
            String action = requette.getParameter ( "action" ) ;
            if ( "F".equals ( action ) ) {
                try {
                    String idParametre = requette.getParameter ( "id" ) ;
                    int id = Integer.parseInt ( idParametre.trim () ); ;
                    Patient p = new Patient ( id ) ;
                    p.getById () ;
                    requette.setAttribute ( "patient" , p );
                    RequestDispatcher dispat = requette.getRequestDispatcher ( FICHE );
                    dispat.forward ( requette , reponse );
                }
                catch ( Exception e ) {
                    throw new ServletException ( "Erreur lors de la selection de la patient p ." , e ) ;
                }
            }
            if ( requette.getParameter ( "id" ) == null ) {
                try {
                    Vector<Patient> listePatient = Patient.getAll ();
                    requette.setAttribute ( "listePatient" , listePatient );
                    RequestDispatcher dispat = requette.getRequestDispatcher ( LISTE );
                    dispat.forward ( requette , reponse );
                }
                catch ( Exception e ) {
                    throw new ServletException ( "Erreur lors de la récupération des patients." , e );
                }                
            }
            else {
                if ( action == null ) {
                    try {
                        PrintWriter out = reponse.getWriter ();
                        String idParametre = requette.getParameter ( "id" ) ;
                        int id = Integer.parseInt ( idParametre.trim () ); 
                        Patient p = new Patient ( id ) ;
                        p.getById () ;

                        Gson gson = new Gson();
                        String pFormatJson = gson.toJson ( p ) ;

                        out.println ( pFormatJson ) ;
                        

                    }
                    catch ( Exception e ) {
                        throw new ServletException ( "Erreur lors de la selection de la patient p ." , e ) ;
                    }
                }                
            }
        }

        private void configurerCors ( HttpServletRequest requette , HttpServletResponse reponse ) {
            String origine = requette.getHeader ( "Origin" ) ;
            if ( "null".equals ( origine ) ) {
                reponse.setHeader ( "Access-Control-Allow-Origin" , "null" );
                reponse.setHeader ( "Vary" , "Origin" );
            }
        }


        @Override
        public void doPost ( HttpServletRequest requette , HttpServletResponse reponse ) throws ServletException , IOException {
            requette.setCharacterEncoding ( "UTF-8" ) ;
            String action = requette.getParameter ( "action" ) ;
            if ( "D".equals ( action ) ) {
                reponse.setContentType ( "application/json" ) ;
                reponse.setCharacterEncoding ( "UTF-8" ) ;
                reponse.setHeader ( "Cache-Control" , "no-store" ) ;
                int id = Integer.parseInt ( requette.getParameter ( "id" ).trim () ) ;
                try {
                    Patient patient = new Patient ( id ) ;
                    patient.delete () ;
                    reponse.setStatus ( HttpServletResponse.SC_OK ) ;
                    reponse.getWriter ().write ( "{\"success\":true,\"message\":\"Patient supprimé avec succès.\"}" );
                }
                catch ( Exception e ) {
                    log ( "Erreur lors de la suppression du patient " + id + "." , e ) ;
                    reponse.setStatus ( HttpServletResponse.SC_INTERNAL_SERVER_ERROR ) ;
                    reponse.getWriter ().write ( "{\"success\":false,\"message\":\"" + e.getMessage() + ".\"}" );
                }
                return ;
            }
            try {
                String numTel = requette.getParameter ( "numTel" ) ;
                String cin = requette.getParameter ( "cin" ) ;
                Long telephone = null ;
                Long numeroCin = null ;
                if ( numTel != null && !numTel.trim ().isEmpty () ) {
                    telephone = Long.valueOf ( numTel.trim () ) ;
                }
                if ( cin != null && !cin.trim ().isEmpty () ) {
                    numeroCin = Long.valueOf ( cin.trim () ) ;
                }
                Patient patient = new Patient (
                    requette.getParameter ( "nom" ) ,
                    requette.getParameter ( "prenom" ) ,
                    new SimpleDateFormat ( "yyyy-MM-dd" ) .parse ( requette.getParameter ( "dateNaissance" ) ) ,
                    requette.getParameter ( "lieuNaissance" ) ,
                    requette.getParameter ( "genre" ).charAt ( 0 ) ,
                    telephone ,
                    numeroCin ,
                    requette.getParameter ( "adresse" )
                ) ;
                patient.save () ;
                reponse.sendRedirect ( requette.getContextPath () + "/patient" ) ;
            }
            catch ( Exception e ) {
                throw new ServletException ( "Erreur lors de la création du patient." , e ) ;
            }
        }



}
