

import dao.MedicamentService;


import entity.*;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        MedicamentService service = new MedicamentService();
        Scanner sc = new Scanner(System.in);

        int choix;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Ajouter un médicament");
            System.out.println("2. Afficher tous les médicaments");
            System.out.println("3. Modifier le prix d’un médicament");
            System.out.println("4. Supprimer un médicament");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {

                case 1 -> {
                    sc.nextLine();
                    System.out.println("Nom commercial : ");
                    String nom = sc.nextLine();

                    System.out.println("Code : ");
                    int code = sc.nextInt();

                    System.out.println("Prix : ");
                    int prix = sc.nextInt();

                    System.out.println("Stock : ");
                    int stock = sc.nextInt();

                    System.out.println("Année expiration : ");
                    int an = sc.nextInt();
                    System.out.println("Mois expiration : ");
                    int mois = sc.nextInt();
                    System.out.println("Jour expiration : ");
                    int jour = sc.nextInt();
                    LocalDate date = LocalDate.of(an, mois, jour);

                    sc.nextLine();
                    System.out.println("Laboratoire : ");
                    String labo = sc.nextLine();


                    Medicament m = new Pommade(nom, code, prix, date, stock, labo);
                    service.ajouter(m);

                    System.out.println("✔ Médicament ajouté !");
                }

                case 2 -> {
                    System.out.println("\n===== LISTE DES MÉDICAMENTS =====");
                    service.afficher();
                }

                case 3 -> {
                    System.out.println("Entrez le code du médicament à modifier : ");
                    int codeModif = sc.nextInt();

                    System.out.println("Nouveau prix : ");
                    int nouveauPrix = sc.nextInt();

                    service.modifierPrix(codeModif, nouveauPrix);
                }

                case 4 -> {
                    System.out.println("Code du médicament à supprimer : ");
                    int codeSup = sc.nextInt();

                    service.supprimer(codeSup);
                }

                case 0 -> System.out.println("Fermeture du programme...");
                default -> System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }
}
