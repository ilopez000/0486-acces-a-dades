package cat.pratfp.gamevault.receptaorm.despres;

import java.util.List;
import java.util.Optional;

/** El contracte: QUÈ es pot fer amb els jocs (no diu COM). */
public interface JocDao {

    /** Tots els jocs, ordenats per id. */
    List<Joc> tots();

    /** El joc amb aquest id, o buit si no existeix. */
    Optional<Joc> perId(int id);

    /** Els jocs d'un gènere, ordenats per id. */
    List<Joc> perGenere(String genere);

    /** Desa un joc nou. En acabar, el joc ja té id. */
    void insereix(Joc joc);

    /** Desa els canvis d'un joc que ja existeix. */
    void actualitza(Joc joc);

    /** Esborra el joc. Retorna false si no existia. */
    boolean esborra(int id);
}
