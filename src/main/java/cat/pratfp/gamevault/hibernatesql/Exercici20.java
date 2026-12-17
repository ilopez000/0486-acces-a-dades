package cat.pratfp.gamevault.hibernatesql;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 20 · Criteria API
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL que genera.
 * 2. Escriu la consulta HQL equivalent.
 * 3. Quins jocs retorna?
 */
public class Exercici20 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            CriteriaBuilder cb = sessio.getCriteriaBuilder();
            CriteriaQuery<Joc> q = cb.createQuery(Joc.class);
            Root<Joc> j = q.from(Joc.class);
            q.select(j)
             .where(cb.equal(j.get("estudi").get("id"), 4),
                    cb.equal(j.get("pegi"), 16))
             .orderBy(cb.asc(j.get("titol")));
            List<Joc> jocs = sessio.createQuery(q).getResultList();

            Consola.mostra(jocs);
        } finally {
            Orm.tanca();
        }
    }
}
