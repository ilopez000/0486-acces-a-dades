package cat.pratfp.gamevault.hibernatesql;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

/** Entitat de la taula ressenya: la nota que un jugador posa a un joc. */
@Entity
@Table(name = "ressenya")
public class Ressenya {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "joc_id")
    private Joc joc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    private Integer nota;

    private String comentari;

    private LocalDate data;

    /** Hibernate necessita un constructor buit per crear els objectes. */
    protected Ressenya() { }

    public Integer getId() { return id; }
    public Joc getJoc() { return joc; }
    public Jugador getJugador() { return jugador; }
    public Integer getNota() { return nota; }
    public String getComentari() { return comentari; }
    public LocalDate getData() { return data; }

    @Override
    public String toString() {
        return id + " · nota " + nota + " · " + comentari;
    }
}
