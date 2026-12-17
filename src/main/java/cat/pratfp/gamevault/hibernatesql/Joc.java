package cat.pratfp.gamevault.hibernatesql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

/** Entitat de la taula joc. Cada joc és d'un estudi. */
@Entity
@Table(name = "joc")
public class Joc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titol;

    private String genere;

    @Column(name = "data_llancament")
    private LocalDate dataLlancament;

    private Integer pegi;

    /** LAZY: l'estudi no es llegeix fins que es fa servir. */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudi_id")
    private Estudi estudi;

    /** Hibernate necessita un constructor buit per crear els objectes. */
    protected Joc() { }

    public Joc(String titol, String genere, LocalDate dataLlancament,
               Integer pegi, Estudi estudi) {
        this.titol = titol;
        this.genere = genere;
        this.dataLlancament = dataLlancament;
        this.pegi = pegi;
        this.estudi = estudi;
    }

    public Integer getId() { return id; }
    public String getTitol() { return titol; }
    public String getGenere() { return genere; }
    public LocalDate getDataLlancament() { return dataLlancament; }
    public Integer getPegi() { return pegi; }
    public Estudi getEstudi() { return estudi; }

    public void setDataLlancament(LocalDate dataLlancament) { this.dataLlancament = dataLlancament; }
    public void setPegi(Integer pegi) { this.pegi = pegi; }

    /** No hi surt l'estudi: si hi fos, escriure un joc enviaria un SELECT més. */
    @Override
    public String toString() {
        return id + " · " + titol + " (" + genere + ", " + dataLlancament + ", PEGI " + pegi + ")";
    }
}
