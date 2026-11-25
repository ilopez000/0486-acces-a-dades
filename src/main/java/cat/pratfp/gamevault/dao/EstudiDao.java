package cat.pratfp.gamevault.dao;

import java.util.List;
import java.util.Optional;

/** Pas 5 (repte): el contracte per als estudis. Ja està fet. */
public interface EstudiDao {

    /** Tots els estudis, ordenats per nom. */
    List<Estudi> tots();

    /** L'estudi amb aquest id, o buit si no existeix. */
    Optional<Estudi> perId(int id);

    /** Els estudis d'un país, ordenats per nom. */
    List<Estudi> perPais(String pais);

    /** Desa un estudi nou i el retorna amb el seu id. */
    Estudi insereix(Estudi estudi);
}
