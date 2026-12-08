package cat.pratfp.gamevault.receptaorm.abans;

import java.time.LocalDate;

/**
 * ABANS: una classe normal de Java. El DAO la omple a mà, columna a
 * columna, a partir del ResultSet.
 */
public class Joc {

    private Integer id;
    private String titol;
    private String genere;
    private LocalDate dataLlancament;
    private Integer pegi;
    private Integer estudiId;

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

    /** El DAO JDBC el necessita per posar l'id que dona la BD. */
    public void setId(Integer id) { this.id = id; }
    public void setTitol(String titol) { this.titol = titol; }
    public void setPegi(Integer pegi) { this.pegi = pegi; }

    @Override
    public String toString() {
        return id + " · " + titol + " (" + genere + ", "
                + dataLlancament + ", PEGI " + pegi + ")";
    }
}
