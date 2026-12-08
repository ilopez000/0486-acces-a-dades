package cat.pratfp.gamevault.receptaorm.despres;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;

/**
 * DESPRÉS: la mateixa classe amb anotacions. Ara és una entitat:
 * Hibernate sap a quina taula i a quines columnes va cada atribut.
 */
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
    @Column(name = "estudi_id")
    private Integer estudiId;

    /** Hibernate el fa servir per crear els objectes que llegeix. */
    protected Joc() { }

    public Joc(String titol, String genere, LocalDate dataLlancament,
               Integer pegi, Integer estudiId) {
        this.titol = titol;
        this.genere = genere;
        this.dataLlancament = dataLlancament;
        this.pegi = pegi;
        this.estudiId = estudiId;
    }

    public Integer getId() { return id; }
    public String getTitol() { return titol; }
    public String getGenere() { return genere; }
    public LocalDate getDataLlancament() { return dataLlancament; }
    public Integer getPegi() { return pegi; }
    public Integer getEstudiId() { return estudiId; }

    // Ja no hi ha setId: l'id el posa Hibernate.
    public void setTitol(String titol) { this.titol = titol; }
    public void setPegi(Integer pegi) { this.pegi = pegi; }

    @Override
    public String toString() {
        return id + " · " + titol + " (" + genere + ", "
                + dataLlancament + ", PEGI " + pegi + ")";
    }
}
