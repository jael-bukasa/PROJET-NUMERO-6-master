package entity;

import java.time.LocalDate;

public class Medicament {
    protected String nomCommercial;
    protected int code;
    protected int prix;
    protected LocalDate dateExpiration;
    protected int stock;
    protected String laboratoire;

    public Medicament() {}

    public Medicament(String nomCommercial, int code, int prix, LocalDate dateExpiration,
                      int stock, String laboratoire) {

        this.nomCommercial = nomCommercial;
        this.code = code;
        this.prix = prix;
        this.dateExpiration = dateExpiration;
        this.stock = stock;
        this.laboratoire = laboratoire;
    }


    public String getNomCommercial() { return nomCommercial; }
    public void setNomCommercial(String nomCommercial) { this.nomCommercial = nomCommercial; }

    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }

    public int getPrix() { return prix; }
    public void setPrix(int prix) { this.prix = prix; }

    public LocalDate getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(LocalDate dateExpiration) { this.dateExpiration = dateExpiration; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public String getLaboratoire() { return laboratoire; }
    public void setLaboratoire(String laboratoire) { this.laboratoire = laboratoire; }
}
