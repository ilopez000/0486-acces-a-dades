package cat.pratfp.gamevault.receptaorm.repte;

import java.util.List;
import java.util.Optional;
import org.hibernate.Session;

/**
 * TODO PAS 5: el DAO dels jugadors amb Hibernate.
 * Fes-te servir de despres.JocDaoHibernate com a model.
 */
public class JugadorDaoHibernate implements JugadorDao {

    private final Session sessio;

    public JugadorDaoHibernate(Session sessio) {
        this.sessio = sessio;
    }

    @Override
    public List<Jugador> tots() {
        // TODO 1: HQL "from Jugador order by id"
        throw new UnsupportedOperationException("TODO 1: tots");
    }

    @Override
    public Optional<Jugador> perNick(String nick) {
        // TODO 2: HQL amb el paràmetre :nick (pista: getSingleResultOrNull)
        throw new UnsupportedOperationException("TODO 2: perNick");
    }

    @Override
    public void insereix(Jugador jugador) {
        // TODO 3: persist dins d'una transacció
        throw new UnsupportedOperationException("TODO 3: insereix");
    }

    @Override
    public boolean esborra(int id) {
        // TODO 4: find + remove dins d'una transacció
        throw new UnsupportedOperationException("TODO 4: esborra");
    }
}
