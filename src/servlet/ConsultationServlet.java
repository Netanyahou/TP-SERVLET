








            // La classe servlet ConsultationServlet .





import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

import jakarta.servlet.* ;
import jakarta.servlet.http.* ;

import modele.*;




public class ConsultationServlet extends HttpServlet {



    // Les ATTRIBUTS :

        // Rien pour l'instant .


    // Les GETTERS :

        // Rien pour l'instant .


    // Les SETTERS :

        // Rien pour l'instant .


    // Les CONSTRUCTEURS :

        public ConsultationServlet () {
            // Vide .
        }

    
    // Les METHODES :

        @Override
        public void doGet ( HttpServletRequest requette , HttpServletResponse reponse ) throws ServletException , IOException {
            try {
                String action = requette.getParameter ( "action" ) ;
                String page = "list.jsp" ;
                if ( "S".equals ( action ) ) {
                    page = "form.jsp" ;
                }
                else if ( "C".equals ( action ) ) {
                    reponse.setContentType ( "application/json" ) ;

                    int idPatient = Integer.parseInt ( requette.getParameter ( "idPatient" ).trim () ) ;
                    Consultation consultation = new Consultation () ;
                    Patient patient = new Patient () ;
                    patient.setId ( idPatient ) ;
                    consultation.setPatient ( patient ) ;
                    
                    consultation.findByPatient () ;
                    Vector<Consultation> liste = consultation.getPatient ().getConsultations () ;
                    
                    PrintWriter out = reponse.getWriter () ;
                    Gson gson = new Gson () ;
                    String listeFormatJson = gson.toJson ( liste ) ;
                    out.println ( listeFormatJson ) ;

                    return ;

                }
                else if ( "FC".equals ( action ) ) {
                    page = "fiche.jsp" ;
                    Consultation cons = new Consultation () ;
                    cons.setId ( Integer.parseInt ( requette.getParameter ( "idConsultation" ).trim () ) ) ;
                    requette.setAttribute ( "consultation" , cons.find () ) ;
                    RequestDispatcher dispat = requette.getRequestDispatcher ( "consultation/" + page ) ;
                    dispat.forward ( requette , reponse ) ;
                }
                else if ( "F".equals ( action ) ) {
                    FiltreConsultation filtre = new FiltreConsultation () ;
                    filtre.setM ( new Medecin ( Integer.parseInt ( requette.getParameter ( "idMedecin" ).trim () ) ) ) ;
                    filtre.setP ( new Patient ( Integer.parseInt ( requette.getParameter ( "idPatient" ).trim () ) ) ) ;
                    filtre.setE ( new EtablissementMedical ( Integer.parseInt ( requette.getParameter ( "idEtablissementMedical" ).trim () ) ) ) ;
                    requette.setAttribute ( "consultations" , ( new FiltreConsultation () ).findWithFilter ( filtre ) ) ;
                }
                else {
                    requette.setAttribute ( "consultations" , ( new FiltreConsultation () ).findWithFilter ( ( new FiltreConsultation () ) ) ) ;
                }
                requette.setAttribute ( "medecins" , ( new Medecin () ).getAll () ) ;
                requette.setAttribute ( "patients" , ( new Patient () ).getAll () ) ;
                requette.setAttribute ( "etablissements" , ( new EtablissementMedical () ).findAll () ) ;
                RequestDispatcher dispat = requette.getRequestDispatcher ( "consultation/" + page ) ;
                dispat.forward ( requette , reponse ) ;
            }
            catch ( Exception e ) {
                throw new ServletException ( "Erreur lors de la selection du medecin." , e ) ;
            }
        }

        @Override
        public void doPost ( HttpServletRequest requette , HttpServletResponse reponse ) throws ServletException , IOException {
            try {
                Medecin m = new Medecin () ;
                m.setId ( Integer.parseInt ( requette.getParameter ( "idMedecin" ).trim () ) ) ;
                Patient p = new Patient () ;
                p.setId ( Integer.parseInt ( requette.getParameter ( "idPatient" ).trim () ) ) ;
                EtablissementMedical e = new EtablissementMedical () ;
                e.setId ( Integer.parseInt ( requette.getParameter ( "idEtablissementMedical" ).trim () ) ) ;
                Consultation c = new Consultation (
                    m , 
                    p , 
                    e , 
                    ( new SimpleDateFormat ( "yyyy-MM-dd" ) ).parse ( requette.getParameter ( "dateConsultation" ) ) ,
                    Double.parseDouble ( requette.getParameter ( "poids" ).trim () ) ,
                    Double.parseDouble ( requette.getParameter ( "temperature" ).trim () ) ,
                    Integer.parseInt ( requette.getParameter ( "sys" ).trim () ) ,
                    Integer.parseInt ( requette.getParameter ( "dia" ).trim () ) ,
                    ( String ) ( requette.getParameter ( "symptomes" ) ) ,
                    ( String ) ( requette.getParameter ( "diagnostique" ) )
                ) ;
                c.save () ;
                reponse.sendRedirect ( requette.getContextPath () + "/patient" ) ;
            }
            catch ( Exception e ) {
                throw new ServletException ( "Erreur lors de la création du medecin." , e ) ;
            }
        }














    
}
