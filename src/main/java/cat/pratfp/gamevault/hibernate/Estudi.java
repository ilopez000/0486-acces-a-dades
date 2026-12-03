package cat.pratfp.gamevault.hibernate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Entitat: cada objecte Estudi és una fila de la taula estudi. */
@Entity
@Table(name = "estudi")
public class Estudi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    private String pais;

    @Column(name = "any_fundacio")
    private Integer anyFundacio;

    /** Hibernate necessita un constructor buit per crear els objectes. */
    protected Estudi() { }

    public Estudi(String nom, String pais, Integer anyFundacio) {
        this.nom = nom;
        this.pais = pais;
        this.anyFundacio = anyFundacio;
    }

    public Integer getId() { return id; }
    public String getNom() { return nom; }
    public String getPais() { return pais; }
    public Integer getAnyFundacio() { return anyFundacio; }

    public void setPais(String pais) { this.pais = pais; }
    public void setAnyFundacio(Integer anyFundacio) { this.anyFundacio = anyFundacio; }

    @Override
    public String toString() {
        return id + " · " + nom + " (" + pais + ", " + anyFundacio + ")";
    }
}
