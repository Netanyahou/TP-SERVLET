
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>

<%@ page import="java.util.Vector" %>
<%@ page import="modele.*" %>

<%
    Object donnees = request.getAttribute ( "medecins" );
    boolean listeTransmise = donnees instanceof Vector<?>;
    Vector<Medecin> listeMedecin = new Vector<Medecin> ();
    if ( listeTransmise ) {
        listeMedecin = (Vector<Medecin>) donnees;
    }
    Vector specs = ( Vector ) request.getAttribute ( "listeSpec" ) ;
    int taille = specs.size () ;
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des medecins | MEDICAL</title>
</head>
<body>
    <h1>ETU005002 !</h1>
    <header>
        <h1>Gestion des medecins</h1>
    </header>
    <main>
        <section>
            <header>
                <h2>Filtre des medecins</h2>
                <form action="medecin" method="get">
                    <input type="text" name="action" value="F" hidden >
                    <label>Nom : </label>
                    <input type="text" name="nom" placeholder="Le nom du medecin a filtrer ...">
                    <br>
                    <label>Les specialites : </label>
                    <br>
                        <% if ( taille == 0 ) { %>
                            <p>La liste des specialites est vide .</p>
                        <% } else { 
                            for ( int i = 0 ; i < taille ; i ++ ) {    
                        %>  
                                <label><% out.println ( ( ( Specialite ) specs.get ( i )).getLibelle () ) ; %></label>
                                <input type="checkbox" name="specialite" value="<% out.println ( ( ( Specialite ) specs.get ( i )).getId () ) ; %>">   
                                <br>
                        <% } } %>
                    <br>
                    <button type="submit">Filtrer</button>
                </form>
                <h2>Liste des medecins</h2>
                <p>Nombre de medecins : <strong><%= listeMedecin.size () %></strong></p>
            </header>
            <table border="1">
                <caption>Informations des medecins</caption>
                <br>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prenom</th>
                        <th>Date naissance</th>
                        <th>Lieu de naissance</th>
                        <th>Genre</th>
                        <th>Les specialites</th>
                    </tr>
                </thead>
                <tbody>
                    <% if ( !listeTransmise ) { %>
                        <tr>
                            <td colspan="6">Aucune liste de medecin n'a ete transmise par la Servlet.</td>
                        </tr>
                    <% }
                    else if ( listeMedecin.isEmpty () ) { %>
                        <tr>
                            <td colspan="6">Aucun patient enregistre dans la base de donnees.</td>
                        </tr>
                    <% }
                    else {
                        for ( Medecin m : listeMedecin ) {
                            Vector<Specialite> spec = m.getSpecialite () ;
                    %>
                        <tr>
                            <td><%= m.getId () %></td>
                            <td><%= m.getNom () %></td>
                            <td><%= m.getPrenom () %></td>
                            <td><%= m.getDateNaissance () %></td>
                            <td><%= m.getLieuNaissance () %></td>
                            <td><%= m.getGenre () %></td>
                            <td>
                                <% if ( spec == null || spec.size () == 0 ) { out.println ( "Pas de specialite !" ) ; }
                                    else {
                                        int t = spec.size () ;
                                        for ( int j = 0 ; j < t ; j ++ ) {
                                            out.println ( ( ( Specialite ) spec.get ( j ) ).getLibelle () ) ;
                                            if ( ! ( j == t - 1 ) ) {
                                                out.println ( " --- " ) ;
                                            }
                                        }
                                    }
                                %>
                            </td>
                        </tr>
                    <%
                        }
                    }
                    %>
                </tbody>
            </table>
        </section>
        <nav aria-label="Navigation des medecins">
            <h2>Actions</h2>
            <p><a href="/santeapp/medecin?action=S">Formulaire</a></p>
            <p><a href="/santeapp/index.html">Accueil</a></p>
        </nav>
    </main>
    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>
</body>
</html>
