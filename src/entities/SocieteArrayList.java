package entities;
import java.util.*;
import interfaces.IGestion;
import interfaces.IRechercheAvancee;

public class SocieteArrayList implements IGestion<Employe>, IRechercheAvancee<Employe> {
    private List<Employe> liste = new ArrayList<>();

    public void ajouterEmploye(Employe e) {
        liste.add(e);
    }

    public boolean rechercherEmploye(String nom) {
        for (Employe e : liste)
            if (e.getNom().equals(nom))
                return true;
        return false;
    }

    public boolean rechercherEmploye(Employe e) {
        return liste.contains(e);
    }

    public void supprimerEmploye(Employe e) {
        liste.remove(e);
    }

    public void displayEmploye() {
        for (Employe e : liste)
            System.out.println(e);
    }

    public void trierEmployeParId() {
        Collections.sort(liste);
    }

    public void trierEmployeParNomDépartementEtGrade() {
        Collections.sort(liste, new Comparator<Employe>() {
            public int compare(Employe e1, Employe e2) {
                int res = e1.getNomDepartement().compareTo(e2.getNomDepartement());
                if (res == 0)
                    res = e1.getGrade() - e2.getGrade();
                if (res == 0)
                    res = e1.getNom().compareTo(e2.getNom());
                return res;
            }
        });
    }

    public List<Employe> rechercherParDepartement(String nomDepartement) {
        List<Employe> res = new ArrayList<>();
        for (Employe e : liste)
            if (e.getNomDepartement().equalsIgnoreCase(nomDepartement))
                res.add(e);
        return res;
    }
}
