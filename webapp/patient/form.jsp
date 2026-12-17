<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>

<%!
    private String echapperHtml ( String valeur ) {
        if ( valeur == null ) {
            return "";
        }
        return valeur
            .replace ( "&", "&amp;" )
            .replace ( "<", "&lt;" )
            .replace ( ">", "&gt;" )
            .replace ( "\"", "&quot;" )
            .replace ( "'", "&#39;" );
    }
%>

<%
    String erreur = (String) request.getAttribute ( "erreur" );
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Ajouter un patient</title>
</head>
<body>
    <h1>ETU005002 !</h1>
    <header>
        <h1>Gestion des patients</h1>
        <p>Formulaire d'enregistrement d'un nouveau patient.</p>
    </header>

    <main>
        <section>
            <h2>Informations personnelles</h2>

            <% if ( erreur != null ) { %>
                <p role="alert"><strong>Erreur :</strong> <%= echapperHtml ( erreur ) %></p>
            <% } %>

            <form action="../patient" method="POST">
                <fieldset>
                    <legend>Identité du patient</legend>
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
                </fieldset>

                <fieldset>
                    <legend>Coordonnées et identification</legend>
                    <p>
                        <label for="numTel">Numéro de téléphone (facultatif) :</label><br>
                        <input type="text" id="numTel" name="numTel" inputmode="numeric" pattern="[0-9]{7,15}" maxlength="15" autocomplete="tel">
                    </p>
                    <p>
                        <label for="cin">Numéro CIN (facultatif) :</label><br>
                        <input type="text" id="cin" name="cin" inputmode="numeric" pattern="[0-9]{1,19}" maxlength="19">
                    </p>
                    <p>
                        <label for="adresse">Adresse :</label><br>
                        <textarea id="adresse" name="adresse" rows="3" maxlength="50" required></textarea>
                    </p>
                </fieldset>

                <p>
                    <button type="submit">Enregistrer le patient</button>
                    <button type="reset">Réinitialiser</button>
                </p>
            </form>
        </section>

        <nav aria-label="Navigation des patients">
            <p><a href="../patient">Consulter la liste des patients</a></p>
            <p><a href="../index.html">Accueil</a></p>
        </nav>
    </main>

    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>
</body>
</html>
