package cat.pratfp.gamevault.hibernatesql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/** Entitat de la taula estudi. Un estudi té molts jocs. */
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

    /** L'altra banda de Joc.estudi. No és cap columna de la taula estudi. */
    @OneToMany(mappedBy = "estudi")
    private List<Joc> jocs = new ArrayList<>();

    /** Hibernate necessita un constructor buit per crear els objectes. */
    protected Estudi() { }

    public Integer getId() { return id; }
    public String getNom() { return nom; }
    public String getPais() { return pais; }
    public Integer getAnyFundacio() { return anyFundacio; }
    public List<Joc> getJocs() { return jocs; }

    @Override
    public String toString() {
        return id + " · " + nom + " (" + pais + ", " + anyFundacio + ")";
    }
}
