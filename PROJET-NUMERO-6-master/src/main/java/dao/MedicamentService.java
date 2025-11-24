package dao;

import entity.Medicament;
import java.util.ArrayList;
import java.util.List;

public class MedicamentService {

    private List<Medicament> liste = new ArrayList<>();

    public void ajouter(Medicament m) {
        liste.add(m);
    }

    public void afficher() {
        if (liste.isEmpty()) {
            System.out.println("Aucun médicament enregistré.");
        } else {
            for (Medicament m : liste) {
                System.out.println(
                        m.getCode() + " - " + m.getNomCommercial() +
                                " | Prix : " + m.getPrix() +
                                " | Stock : " + m.getStock()
                );
            }
        }
    }

    public void modifierPrix(int code, int nouveauPrix) {
        for (Medicament m : liste) {
            if (m.getCode() == code) {
                m.setPrix(nouveauPrix);
                System.out.println("✔ Prix modifié !");
                return;
            }
        }
        System.out.println("⚠ Médicament non trouvé !");
    }

    public void supprimer(int code) {
        boolean removed = liste.removeIf(m -> m.getCode() == code);

        if (removed) {
            System.out.println("✔ Médicament supprimé !");
        } else {
            System.out.println("⚠ Code introuvable !");
        }
    }
}
