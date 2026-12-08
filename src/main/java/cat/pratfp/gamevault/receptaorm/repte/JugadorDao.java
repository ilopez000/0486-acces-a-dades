package cat.pratfp.gamevault.receptaorm.repte;

import java.util.List;
import java.util.Optional;

/** El contracte dels jugadors. Aquesta interfície NO s'ha de tocar. */
public interface JugadorDao {

    /** Tots els jugadors, ordenats per id. */
    List<Jugador> tots();

    /** El jugador amb aquest nick, o buit si no existeix. */
    Optional<Jugador> perNick(String nick);

    /** Desa un jugador nou. En acabar, el jugador ja té id. */
    void insereix(Jugador jugador);

    /** Esborra el jugador. Retorna false si no existia. */
    boolean esborra(int id);
}
