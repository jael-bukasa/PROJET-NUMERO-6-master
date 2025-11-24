package entity;

import java.time.LocalDate;

public class Sirop extends Medicament {

    private float volume;
    private String nomSirop;

    public Sirop(String nomCommercial, int code, int prix, LocalDate dateExpiration,
                 int stock, String laboratoire, float volume, String nomSirop) {

        super(nomCommercial, code, prix, dateExpiration, stock, laboratoire);

        this.volume = volume;
        this.nomSirop = nomSirop;
    }
}
