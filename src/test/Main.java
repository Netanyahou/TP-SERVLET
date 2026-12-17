package test ;

import modele.Patient;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Vector;

public class Main {

    public static void main ( String[] args ) throws Exception {
        System.out.println ( "SYSTEME DE GESTION MEDICAL" );

        SimpleDateFormat formatDate = new SimpleDateFormat ( "yyyy-MM-dd" );
        formatDate.setLenient ( false );
        Date naissance = formatDate.parse ( "2008-09-02" );

        Patient p = new Patient (
            "RAJERY",
            "Karl",
            naissance,
            "Morondava",
            'F',
            null,
            null,
            "Betongolo"
        );

        p.save ();

        Vector<Patient> patients = Patient.getAll ();

        for ( Patient patient : patients ) {
            System.out.println ( "----------------------------------------" );
            System.out.println ( "ID : " + patient.getId () );
            System.out.println ( "Nom : " + patient.getNom () );
            System.out.println ( "Prénom : " + patient.getPrenom () );
            System.out.println ( "Date de naissance : " + patient.getDateNaissance () );
            System.out.println ( "Lieu de naissance : " + patient.getLieuNaissance () );
            System.out.println ( "Genre : " + patient.getGenre () );
            System.out.println ( "Téléphone : " + patient.getNumTel () );
            System.out.println ( "CIN : " + patient.getCin () );
            System.out.println ( "Adresse : " + patient.getAdresse () );
            System.out.println ( "----------------------------------------" );
        }
    }
}
