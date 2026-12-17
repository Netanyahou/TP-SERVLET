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

    int tailleMedecin = medecins.size () ;
    int taillePatient = patients.size () ;
    int tailleEtablissement = etablissements.size () ;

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
        <h1>Gestion des consultations</h1>
        <p>Formulaire d'enregistrement d'une nouvelles consultation .</p>
    </header>
    <main>

        <section>
            <h2>Informations requises</h2>
            <form action="../santeapp/consultation" method="POST" >
                <fieldset>
                    <legend>Saisie d'une consultation</legend>
                    <p>
                        <label>Medecin :</label><br>
                        <select name="idMedecin">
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
                    <p>
                        <label>Date de consultation :</label><br>
                        <input type="date" name="dateConsultation" required >
                    </p>
                    <p>
                        <label>Poids :</label><br>
                        <input type="number" step="0.10"  name="poids" required >
                    </p>
                    <p>
                        <label>Temperature :</label><br>
                        <input type="number" step="0.10" name="temperature" required >
                    </p>
                    <p>
                        <label>Systoliques :</label><br>
                        <input type="number" name="sys" required >
                    </p>
                    <p>
                        <label>Diastolique :</label><br>
                        <input type="number" name="dia" required >
                    </p>
                    <p>
                        <label>Symptomes :</label><br>
                        <input type="text" name="" required >
                    </p>
                    <p>
                        <label>Diagnostique :</label><br>
                        <input type="text" name="diagnostique" required >
                    </p>
                </fieldset>
                <p>
                    <button type="submit">Enregistrer</button>
                    <button type="reset">Réinitialiser</button>
                </p>
            </form>
        </section>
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
