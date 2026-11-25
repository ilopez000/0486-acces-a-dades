package cat.pratfp.gamevault.dao;

import java.util.List;
import java.util.Optional;

/**
 * El contracte: QUÈ es pot fer amb els jocs. No diu res de COM es fa
 * (ni SQL, ni Connection, ni ResultSet).
 */
public interface JocDao {

    /** Tots els jocs, ordenats per id. */
    List<Joc> tots();

    /** El joc amb aquest id, o buit si no existeix. */
    Optional<Joc> perId(int id);

    /** Els jocs d'un gènere, ordenats per id. */
    List<Joc> perGenere(String genere);

    /** Quants jocs hi ha. */
    int compta();

    /** Desa un joc nou i el retorna amb l'id que li han donat. */
    Joc insereix(Joc joc);

    /** Canvia les dades d'un joc que ja existeix. */
    boolean actualitza(Joc joc);

    /** Esborra el joc. Retorna false si no existia. */
    boolean esborra(int id);
}
