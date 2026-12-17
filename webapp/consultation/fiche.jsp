
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>
<%@ page import="modele.Consultation" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>
<%
    Consultation consultation = (Consultation) request.getAttribute ( "consultation" );
    SimpleDateFormat formatDate = new SimpleDateFormat ( "dd/MM/yyyy" );
    Date date = consultation.getDateConsultation ();
    String dateConsultation = date == null ? "" : formatDate.format ( date );
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche de la consultation | MEDICAL</title>
</head>
<body>
    <h1>ETU005002 !</h1>
    <header>
        <h1>Gestion des consultations</h1>
        <p>Informations detaillees de la consultation.</p>
    </header>
    <main>
        <section>
            <header>
                <h2>Fiche de la consultation</h2>
            </header>
            <table border="1">
                <caption>Informations de la consultation</caption>
                <tbody>
                    <tr>
                        <th scope="row">Identifiant</th>
                        <td><%= consultation.getId () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Patient</th>
                        <td><%= consultation.getPatient ().getNom () %> <%= consultation.getPatient ().getPrenom () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Médecin</th>
                        <td><%= consultation.getMedecin ().getNom () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Établissement médical</th>
                        <td><%= consultation.getEtablissementMedical ().getLibelle () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Date de consultation</th>
                        <td><%= dateConsultation %></td>
                    </tr>
                    <tr>
                        <th scope="row">Poids</th>
                        <td><%= consultation.getPoids () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Température</th>
                        <td><%= consultation.getTemperature () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Pression systolique</th>
                        <td><%= consultation.getSystolique () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Pression diastolique</th>
                        <td><%= consultation.getDiastolique () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Symptômes</th>
                        <td><%= consultation.getSymptomes () %></td>
                    </tr>
                    <tr>
                        <th scope="row">Diagnostic</th>
                        <td><%= consultation.getDiagnostique () %></td>
                    </tr>
                </tbody>
            </table>
        </section>
        <nav aria-label="Navigation des consultations">
            <h2>Actions</h2>
            <p><a href="<%= request.getContextPath () %>/consultation">Retour à la liste des consultations</a></p>
            <p><a href="<%= request.getContextPath () %>/index.html">Accueil</a></p>
        </nav>
    </main>
    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>
</body>
</html>
