package cat.pratfp.gamevault.hibernatesql;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

/** Entitat de la taula jugador. */
@Entity
@Table(name = "jugador")
public class Jugador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nick;

    private String email;

    @Column(name = "data_alta")
    private LocalDate dataAlta;

    private String ciutat;

    /** Hibernate necessita un constructor buit per crear els objectes. */
    protected Jugador() { }

    public Jugador(String nick, String email, LocalDate dataAlta, String ciutat) {
        this.nick = nick;
        this.email = email;
        this.dataAlta = dataAlta;
        this.ciutat = ciutat;
    }

    public Integer getId() { return id; }
    public String getNick() { return nick; }
    public String getEmail() { return email; }
    public LocalDate getDataAlta() { return dataAlta; }
    public String getCiutat() { return ciutat; }

    public void setCiutat(String ciutat) { this.ciutat = ciutat; }

    @Override
    public String toString() {
        return id + " · " + nick + " (" + ciutat + ")";
    }
}
