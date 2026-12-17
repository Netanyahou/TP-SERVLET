
<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         session="false" %>

<%@ page import="java.util.Vector" %>
<%@ page import="modele.Patient" %>

<%!
    private String echapperHtml ( Object valeur ) {
        if ( valeur == null ) {
            return "";
        }

        return valeur.toString ()
            .replace ( "&", "&amp;" )
            .replace ( "<", "&lt;" )
            .replace ( ">", "&gt;" )
            .replace ( "\"", "&quot;" )
            .replace ( "'", "&#39;" );
    }
%>

<%
    Object donnees = request.getAttribute ( "listePatient" );
    boolean listeTransmise = donnees instanceof Vector<?>;
    Vector<Patient> listePatient = new Vector<Patient> ();

    if ( listeTransmise ) {
        for ( Object element : (Vector<?>) donnees ) {
            if ( element instanceof Patient ) {
                listePatient.add ( (Patient) element );
            }
        }
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des patients | MEDICAL</title>
    <script>
        function afficherMessage ( texte , erreur = false ) {
            const message = document.getElementById ( "message" );
            message.textContent = texte;
            message.hidden = false;
            message.setAttribute ( "role" , erreur ? "alert" : "status" );
        }
        async function supprimerPatient ( bouton ) {
            const id = bouton.id ;
            if ( !window.confirm ( "Voulez-vous vraiment supprimer le patient numero " + id + " ?" ) ) {
                return;
            }
            const ligne = document.getElementById ( "patient-" + id );
            if ( ligne === null ) {
                afficherMessage ( "Impossible de retrouver le patient dans la liste." , true );
                return;
            }
            bouton.disabled = true ;
            const donnees = new URLSearchParams ();
            donnees.append ( "action" , "D" );
            donnees.append ( "id" , id );
            try {
                const response = await fetch (
                    document.body.dataset.contextPath + "/patient" ,
                    {
                        method: "POST",
                        body: donnees,
                        headers: {
                            "Accept": "application/json"
                        }
                    }
                ) ;
                let resultat ;
                try {
                    resultat = await response.json () ;
                }
                catch ( erreur ) {
                    throw new Error ( "Le serveur n'a pas renvoye une reponse JSON valide (HTTP " + response.status + ")." );
                }
                if ( ! response.ok ) {
                    throw new Error ( resultat.message || "Erreur HTTP " + response.status );
                }
                if ( ! resultat || resultat.success !== true ) {
                    throw new Error ( resultat && resultat.message ? resultat.message : "La suppression du patient a echoue." ) ;
                }
                ligne.remove () ;
                const nombrePatients = document.getElementById ( "nombrePatients" );
                const nombreActuel = Number ( nombrePatients.textContent );
                nombrePatients.textContent = String ( Math.max ( 0 , nombreActuel - 1 ) );

                const corps = document.getElementById ( "listePatients" ) ;
                if ( corps.querySelector ( "tr[id^='patient-']" ) === null ) {
                    const nouvelleLigne = document.createElement ( "tr" );
                    const cellule = document.createElement ( "td" );
                    cellule.colSpan = 4;
                    cellule.textContent = "Aucun patient enregistre dans la base de donnees.";
                    nouvelleLigne.appendChild ( cellule );
                    corps.appendChild ( nouvelleLigne );
                }
                afficherMessage ( resultat.message || "Le patient numero " + id + " a ete supprime avec succès." ) ;
            }
            catch ( error ) {
                afficherMessage ( "echec de la suppression du patient numero " + id + " : " + error.message , true ) ;
                bouton.disabled = false ;
            }
        }
        document.addEventListener ( "DOMContentLoaded" , () =>  {
            const boutons = document.querySelectorAll ( "#listePatients button[id]" ) ;
            boutons.forEach ( ( bouton ) => {
                bouton.addEventListener ( "click" , () => {
                    supprimerPatient ( bouton );
                });
            });
        });
    </script>
</head>
<body data-context-path="<%= echapperHtml ( request.getContextPath () ) %>">
    <h1>ETU005002 !</h1>
    <header>
        <h1>Gestion des patients</h1>
    </header>

    <main>
        <section>
            <header>
                <h2>Liste des patients</h2>
                <p>Nombre de patients : <strong id="nombrePatients"><%= listePatient.size () %></strong></p>
            </header>

            <p id="message" role="status" aria-live="polite" hidden></p>

            <table border="1">
                <caption>Informations des patients</caption>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Suppression</th>
                        <th>Fiche</th>
                    </tr>
                </thead>
                <tbody id="listePatients">
                    <% if ( !listeTransmise ) { %>
                        <tr>
                            <td colspan="4">Aucune liste de patients n'a ete transmise par la Servlet.</td>
                        </tr>
                    <% }
                    else if ( listePatient.isEmpty () ) { %>
                        <tr>
                            <td colspan="4">Aucun patient enregistre dans la base de donnees.</td>
                        </tr>
                    <% }
                    else {
                        for ( Patient patient : listePatient ) {
                    %>
                        <tr id="patient-<%= patient.getId () %>">
                            <td><%= patient.getId () %></td>
                            <td><%= echapperHtml ( patient.getNom () ) %></td>
                            <td>
                                <button type="button" id="<%= patient.getId () %>">Supprimer</button>
                            </td>
                            <td>
                                <form method="get" action="<%= request.getContextPath () %>/patient">
                                    <input type="hidden" name="action" value="F">
                                    <input type="hidden" name="id" value="<%= patient.getId () %>">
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

        <nav aria-label="Navigation des patients">
            <h2>Actions</h2>
            <p><a href="<%= request.getContextPath () %>/patient/form.jsp">Formulaire</a></p>
            <p><a href="<%= request.getContextPath () %>/index.html">Accueil</a></p>
        </nav>
    </main>

    <footer>
        <p>Application MEDICAL - Gestion des patients</p>
    </footer>
</body>
</html>
