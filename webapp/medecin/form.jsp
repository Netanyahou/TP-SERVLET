<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>
<%@ page import="java.util.*" %>
<%@ page import="modele.*" %>


<%
    
    Vector specs = ( Vector ) request.getAttribute ( "listeSpec" ) ;
    int taille = specs.size () ;

%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ajouter un medecin !</title>
</head>
<body>
    <h1>ETU005002 !</h1>
    <header>
        <h1>Gestion des medecins</h1>
        <p>Formulaire d'enregistrement d'un nouveau medecin.</p>
    </header>
    <main>
        <section>
            <h2>Informations personnelles</h2>
            <form action="../santeapp/medecin" method="POST">
                <fieldset>
                    <legend>Identité du medecin</legend>
                    <p>
                        <label for="nom">Nom :</label><br>
                        <input type="text" id="nom" name="nom" maxlength="50" required autocomplete="family-name">
                    </p>
                    <p>
                        <label for="prenom">Prénom :</label><br>
                        <input type="text" id="prenom" name="prenom" maxlength="50" required autocomplete="given-name">
                    </p>
                    <p>
                        <label for="dateNaissance">Date de naissance :</label><br>
                        <input type="date" id="dateNaissance" name="dateNaissance" required>
                    </p>
                    <p>
                        <label for="lieuNaissance">Lieu de naissance :</label><br>
                        <input type="text" id="lieuNaissance" name="lieuNaissance" maxlength="50" required>
                    </p>
                    <p>
                        <label for="genre">Genre :</label><br>
                        <select id="genre" name="genre" required>
                            <option value="">-- Sélectionner --</option>
                            <option value="M">Masculin</option>
                            <option value="F">Féminin</option>
                        </select>
                    </p>
                    <p>
                        <label for="specialite">Specialite :</label><br>
                        <% if ( taille == 0 ) { %>
                            <p>La liste des specialites est vide .</p>
                        <% } else { 
                            for ( int i = 0 ; i < taille ; i ++ ) {    
                        %>  
                                <label><% out.println ( ( ( Specialite ) specs.get ( i )).getLibelle () ) ; %></label>
                                <input type="checkbox" name="specialite" value="<% out.println ( ( ( Specialite ) specs.get ( i )).getId () ) ; %>">   
                                <br>
                        <% } } %>
                    </p>
                </fieldset>
                <p>
                    <button type="submit">Enregistrer le medecin</button>
                    <button type="reset">Réinitialiser</button>
                </p>
            </form>
        </section>

        <nav aria-label="Navigation des patients">
            <p><a href="/santeapp/patient">Consulter la liste des patients</a></p>
            <p><a href="/santeapp/index.html">Accueil</a></p>
        </nav>
    </main>

    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>
</body>
</html>
