package entity;

import java.time.LocalDate;

public class Comprime extends Medicament {

    private int nombreComprime;
    private String nomComprime;
    private String couleur;
    private int dose;

    public Comprime(String nomCommercial, int code, int prix,
                    LocalDate dateExpiration, int stock, String laboratoire,
                    int nombreComprime, String nomComprime, String couleur, int dose) {

        super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);

        this.nombreComprime = nombreComprime;
        this.nomComprime = nomComprime;
        this.couleur = couleur;
        this.dose = dose;
    }
}
