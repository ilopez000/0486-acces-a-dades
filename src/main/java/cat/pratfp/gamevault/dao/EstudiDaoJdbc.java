package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

/**
 * Pas 5 (repte): implementa els quatre mètodes. Copia l'estructura
 * de JocDaoJdbc: un mètode privat aEstudi(ResultSet) i un
 * try-with-resources per mètode que converteix la SQLException en
 * DaoException.
 */
public class EstudiDaoJdbc implements EstudiDao {

    private final Connection con;

    public EstudiDaoJdbc(Connection con) {
        this.con = con;
    }

    @Override
    public List<Estudi> tots() {
        // TODO Pas 5.1: SELECT id, nom, pais, any_fundacio FROM estudi
        //      ORDER BY nom
        throw new UnsupportedOperationException("TODO Pas 5.1");
    }

    @Override
    public Optional<Estudi> perId(int id) {
        // TODO Pas 5.2: ... WHERE id = ?
        throw new UnsupportedOperationException("TODO Pas 5.2");
    }

    @Override
    public List<Estudi> perPais(String pais) {
        // TODO Pas 5.3: ... WHERE pais = ? ORDER BY nom
        throw new UnsupportedOperationException("TODO Pas 5.3");
    }

    @Override
    public Estudi insereix(Estudi estudi) {
        // TODO Pas 5.4: INSERT amb RETURN_GENERATED_KEYS
        //      (any_fundacio pot ser null: setObject amb Types.SMALLINT)
        throw new UnsupportedOperationException("TODO Pas 5.4");
    }
}
