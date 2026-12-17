<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>
<%@ page import="java.util.*" %>
<%@ page import="modele.*" %>

<%
    
    
    Vector medecins = ( Vector ) request.getAttribute ( "medecins" ) ;
    Vector patients = ( Vector ) request.getAttribute ( "patients" ) ;
    Vector etablissements = ( Vector ) request.getAttribute ( "etablissements" ) ;
    Vector consultations = ( Vector ) request.getAttribute ( "consultations" ) ;

    int tailleMedecin = medecins.size () ;
    int taillePatient = patients.size () ;
    int tailleEtablissement = etablissements.size () ;
    int tailleConsultation = consultations.size () ;

%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ajouter une consultation !</title>

    

</head>
<body>
    <h1>ETU005002 !</h1>
    <header>
        <h1>Affichage des consultations</h1>
    </header>
    <main>
        <section>
            <header>
                <h2>Filtre des consultations !</h2>
                <form action="../santeapp/consultation" method="GET" >
                    <fieldset>
                        <legend>Filtrage des consultations : </legend>
                        <p>
                            <input type="text" name="action" value="F" hidden >
                            <label>Medecin :</label><br>
                            <select name="idMedecin">
                                <option value="0" selected >Tous</option>
                                <% 
                                    if ( tailleMedecin == 0 ) {
                                %>
                                    <option value="">La liste des Medecins est vide .</option>
                                <%
                                    } 
                                    else {
                                        for ( int i = 0 ; i < tailleMedecin ; i ++ ) {
                                            Medecin m = ( Medecin ) medecins.get ( i ) ;
                                %>
                                            <option value="<% out.println ( m.getId () ) ; %>"><% out.println ( m.getNom () ) ; %></option>        
                                <%
                                        }
                                    }
                                %>
                                <%  %>
                            </select>
                        </p>
                        <p>
                            <label>Patient :</label><br>
                            <select name="idPatient">
                                <option value="0" selected >Tous</option>
                                <% 
                                    if ( taillePatient == 0 ) {
                                %>
                                    <option value="">La liste des Patients est vide .</option>
                                <%
                                    } 
                                    else {
                                        for ( int i = 0 ; i < taillePatient ; i ++ ) {
                                            Patient p = ( Patient ) patients.get ( i ) ;
                                %>
                                            <option value="<% out.println ( p.getId () ) ; %>"><% out.println ( p.getNom () ) ; %></option>        
                                <%
                                        }
                                    }
                                %>
                                <%  %>
                            </select>
                        </p>
                        <p>
                            <label>Etablissement Medical :</label><br>
                            <select name="idEtablissementMedical">
                                <option value="0" selected >Tous</option>
                                <% 
                                    if ( tailleEtablissement == 0 ) {
                                %>
                                    <option value="">La liste des Etablissements est vide .</option>
                                <%
                                    } 
                                    else {
                                        for ( int i = 0 ; i < tailleEtablissement ; i ++ ) {
                                            EtablissementMedical e = ( EtablissementMedical ) etablissements.get ( i ) ;
                                %>
                                            <option value="<% out.println ( e.getId () ) ; %>"><% out.println ( e.getLibelle () ) ; %></option>        
                                <%
                                        }
                                    }
                                %>
                                <%  %>
                            </select>
                        </p>
                    </fieldset>
                    <p>
                        <button type="submit">FILTRER</button>
                    </p>
                </form>                
            </header>
            <table border="1">
                <caption>Informations des consultations</caption>
                <br>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Id Patient</th>
                        <th>Id Medecin</th>
                        <th>Id Etablissement Medical</th>
                        <th>Date consultation</th>
                        <th>Fiche</th>
                    </tr>
                </thead>
                <tbody>
                    <% if ( tailleConsultation == 0 ) { %>
                        <tr>
                            <td colspan="6">Aucune liste de consultation n'a ete transmise par la Servlet.</td>
                        </tr>
                    <% }
                    else if ( consultations.isEmpty () ) { %>
                        <tr>
                            <td colspan="6">Aucun consultation enregistre dans la base de donnees.</td>
                        </tr>
                    <% }
                    else {
                        for ( int i = 0 ; i < tailleConsultation ; i ++ ) {
                            Consultation c = ( Consultation ) consultations.get ( i ) ;
                    %>
                        <tr>
                            <td><%= c.getId () %></td>
                            <td><%= c.getPatient ().getId () %></td>
                            <td><%= c.getMedecin ().getId () %></td>
                            <td><%= c.getEtablissementMedical ().getId () %></td>
                            <td><%= c.getDateConsultation () %></td>
                            <td>
                                <form method="get" action="/santeapp/consultation">
                                    <input type="hidden" name="action" value="FC">
                                    <input type="hidden" name="idConsultation" value="<%= c.getId () %>">
                                    <button type="submit">Fiche</button>
                                </form>
                            </td>
                        </tr>
                    <%
                        }
                    }
                    %>
                </tbody>
            </table>
        </section>
        <br>
        <hr>
        <br>
        <br>



        <nav aria-label="Navigation des patients">
            <p><a href="/santeapp/medecin">Consulter la liste des medecins</a></p>
            <p><a href="/santeapp/patient">Consulter la liste des patients</a></p>
            <p><a href="/santeapp/index.html">Accueil</a></p>
        </nav>
    </main>

    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>
</body>
</html>
