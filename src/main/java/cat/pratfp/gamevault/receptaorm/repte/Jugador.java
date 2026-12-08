package cat.pratfp.gamevault.receptaorm.repte;

import java.time.LocalDate;

/**
 * Un jugador de la taula jugador.
 * TODO PAS 2: converteix-la en entitat (anotacions i constructor buit).
 */
public class Jugador {

    private Integer id;
    private String nick;
    private String email;
    private LocalDate dataAlta;
    private String ciutat;

    public Jugador(String nick, String email, LocalDate dataAlta,
                   String ciutat) {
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

    /** El DAO JDBC el necessita per posar l'id que dona la BD. */
    public void setId(Integer id) { this.id = id; }

    @Override
    public String toString() {
        return id + " · " + nick + " (" + ciutat + ", alta " + dataAlta
                + ")";
    }
}
