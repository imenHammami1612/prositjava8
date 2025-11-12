package main;
import entities.Employe;
import entities.SocieteArrayList;
public class Main {
    public static void main(String[] args) {
        SocieteArrayList s = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ben Salah", "Informatique", 3);
        Employe e2 = new Employe(2, "Sami", "Trabelsi", "RH", 2);
        Employe e3 = new Employe(3, "Amira", "Hammami", "Informatique", 5);

        s.ajouterEmploye(e1);
        s.ajouterEmploye(e2);
        s.ajouterEmploye(e3);

        s.displayEmploye();

        System.out.println("Recherche par nom (Ali) : " + s.rechercherEmploye("Ali"));
        System.out.println("Recherche par département Informatique : " + s.rechercherParDepartement("Informatique"));

        System.out.println("\nTri par ID :");
        s.trierEmployeParId();
        s.displayEmploye();

        System.out.println("\nTri par département et grade :");
        s.trierEmployeParNomDépartementEtGrade();
        s.displayEmploye();
    }
}
