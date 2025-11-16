public class Main {
    public static void main(String[] args) {

        SocieteArrayList societe = new SocieteArrayList();

        Employe e1 = new Employe(1, "Ali", "Ahmed", "IT", 3);
        Employe e2 = new Employe(2, "Sami", "Nour", "RH", 2);
        Employe e3 = new Employe(3, "Ali", "Omar", "IT", 1);

        societe.ajouterEmploye(e1);
        societe.ajouterEmploye(e2);
        societe.ajouterEmploye(e3);

        System.out.println("— Liste initiale —");
        societe.displayEmploye();

        System.out.println("\n— Tri par ID —");
        societe.trierEmployeParId();
        societe.displayEmploye();

        System.out.println("\n— Tri par Département puis Grade —");
        societe.trierEmployeParNomDépartementEtGrade();
        societe.displayEmploye();
    }
}
