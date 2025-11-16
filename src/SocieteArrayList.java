import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class SocieteArrayList implements IGestion<Employe> {

    private ArrayList<Employe> list = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        list.add(e);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : list) {
            if (e.getNom().equalsIgnoreCase(nom))
                return true;
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe t) {
        return list.contains(t);
    }

    @Override
    public void supprimerEmploye(Employe t) {
        list.remove(t);
    }

    @Override
    public void displayEmploye() {
        for (Employe e : list) {
            System.out.println(e);
        }
    }

    // Tri par ID (Comparable dans Employe)
    @Override
    public void trierEmployeParId() {
        Collections.sort(list);
    }

    // Tri par nomDepartement PUIS grade (Comparator)
    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        Collections.sort(list, new Comparator<Employe>() {
            @Override
            public int compare(Employe e1, Employe e2) {
                int depCompare = e1.getNomDepartement()
                        .compareToIgnoreCase(e2.getNomDepartement());
                if (depCompare != 0) return depCompare;

                return Integer.compare(e1.getGrade(), e2.getGrade());
            }
        });
    }
}
