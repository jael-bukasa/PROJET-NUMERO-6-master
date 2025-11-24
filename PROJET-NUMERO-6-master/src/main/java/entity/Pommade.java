package entity;

import java.time.LocalDate;

public class Pommade extends Medicament {

    public Pommade(String nomCommercial, int code, int prix,
                   LocalDate dateExpiration, int stock, String laboratoire) {

        super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);
    }
}
