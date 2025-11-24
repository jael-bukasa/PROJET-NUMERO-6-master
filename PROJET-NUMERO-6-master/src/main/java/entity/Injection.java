package entity;

import java.time.LocalDate;

public class Injection extends Medicament {

    private String typeAiguille;
    private String indication;

    public Injection(String nomCommercial, int code, int prix, LocalDate dateExpiration,
                     int stock, String laboratoire, String typeAiguille, String indication) {

        super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);

        this.typeAiguille = typeAiguille;
        this.indication = indication;
    }
}
