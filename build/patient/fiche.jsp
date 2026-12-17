
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>

<%@ page import="modele.Patient" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Date" %>

<%
    Object donnees = request.getAttribute ( "patient" );
    boolean patientTransmis = donnees instanceof Patient;
    Patient patient = patientTransmis ? (Patient) donnees : null;

    SimpleDateFormat formatDate = new SimpleDateFormat ( "dd/MM/yyyy" );

    String dateNaissance = "";
    String genre = "";
    String numTel = "Non renseigné";
    String cin = "Non renseigné";

    if ( patientTransmis ) {
        Date date = patient.getDateNaissance ();

        dateNaissance = date == null ? "" : formatDate.format ( date );

        genre = patient.getGenre () == null
            ? ""
            : String.valueOf ( patient.getGenre () );

        numTel = patient.getNumTel () == null
            ? "Non renseigné"
            : String.valueOf ( patient.getNumTel () );

        cin = patient.getCin () == null
            ? "Non renseigné"
            : String.valueOf ( patient.getCin () );
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche du patient | MEDICAL</title>
</head>
<body>
    <h1>ETU005002 !</h1>
    <header>
        <h1>Gestion des patients</h1>
        <p>Informations detaillees du patient.</p>
    </header>
    <main>
        <section>
            <header>
                <h2>Fiche du patient</h2>
            </header>
            <% if ( !patientTransmis ) { %>
                <p>Aucune information sur le patient n'a été transmise par la Servlet.</p>
            <% }
            else { %>
                <table border="1">
                    <caption>Informations personnelles du patient</caption>
                    <tbody>
                        <tr>
                            <th scope="row">Identifiant</th>
                            <td><%= patient.getId () %></td>
                        </tr>
                        <tr>
                            <th scope="row">Nom</th>
                            <td><%= patient.getNom () %></td>
                        </tr>
                        <tr>
                            <th scope="row">Prénom</th>
                            <td><%= patient.getPrenom () %></td>
                        </tr>
                        <tr>
                            <th scope="row">Date de naissance</th>
                            <td><%= dateNaissance %></td>
                        </tr>
                        <tr>
                            <th scope="row">Lieu de naissance</th>
                            <td><%= patient.getLieuNaissance () %></td>
                        </tr>
                        <tr>
                            <th scope="row">Genre</th>
                            <td><%= genre %></td>
                        </tr>
                        <tr>
                            <th scope="row">Numéro de téléphone</th>
                            <td><%= numTel %></td>
                        </tr>
                        <tr>
                            <th scope="row">CIN</th>
                            <td><%= cin %></td>
                        </tr>
                        <tr>
                            <th scope="row">Adresse</th>
                            <td><%= patient.getAdresse () %></td>
                        </tr>
                    </tbody>
                </table>
            <% } %>
                <br>
                <br>
                <button
                    type="button"
                    id="boutonConsultation"
                    data-id-patient="<%= patient.getId () %>">
                    Cliquer pour voir les consultations
                </button>
            <br>
            <br>
            <br>
            <div id="resultatConsultations"></div>
        </section>
        <nav aria-label="Navigation des patients">
            <h2>Actions</h2>
            <p>
                <a href="patient">Retour à la liste des patients</a>
            </p>
            <p>
                <a href="index.html">Accueil</a>
            </p>
        </nav>
    </main>
    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>




<script>
    const bouton = document.getElementById ( "boutonConsultation" ) ; 
    const resultat = document.getElementById ( "resultatConsultations" ) ; 
    if ( bouton !== null ) {
        bouton.addEventListener ( "click" , async function () { 
            const id = bouton.dataset.idPatient ;
            const url = "<%= request.getContextPath () %>/consultation?action=C&idPatient=" + id ;
            resultat.textContent = "Attend un peu ..." ;
            try {
                const reponse = await fetch ( url ) ;
                if ( ! reponse.ok ) {
                    throw new Error ( "Erreur HTTP : " + reponse.status ) ;
                }
                const consultations = await reponse.json () ;
                if ( consultations.length === 0 ) {
                    resultat.textContent = "Aucune consultation trouvee." ;
                    return ;
                }
                const table = document.createElement ( "table" ) ;
                table.border = "1" ;
                const colonnes = [ "ID", "Date", "Poids", "Temperature", "Systolique", "Diastolique", "Symptomes", "Diagnostique" ] ;
                const entete = table.createTHead ().insertRow () ;
                colonnes.forEach ( nom => {
                    const th = document.createElement ( "th" ) ;
                    th.textContent = nom ;
                    entete.appendChild ( th ) ;
                } ) ; 
                const corps = table.createTBody () ;
                consultations.forEach ( c => {
                    const ligne = corps.insertRow () ;
                    const valeurs = [
                        c.id,
                        c.dateConsultation,
                        c.poids,
                        c.temperature,
                        c.systolique,
                        c.diastolique,
                        c.symptomes,
                        c.diagnostique
                    ] ;
                    valeurs.forEach ( valeur => {
                        const cellule = ligne.insertCell () ;
                        cellule.textContent = valeur ?? "" ;
                    } ) ;
                } ) ;
                resultat.replaceChildren ( table ) ;
            }
            catch ( erreur ) {
                resultat.textContent = "Erreur : " + erreur.message ;
            }
        } ) ;
    }
</script>

</body>
</html>
