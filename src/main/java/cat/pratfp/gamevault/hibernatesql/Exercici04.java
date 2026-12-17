package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

/**
 * Exercici 4 · Jocs d'un any (BETWEEN amb dates)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Quin nom té la columna a la base de dades?
 * 2. Quins jocs surten i en quin ordre?
 */
public class Exercici04 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Joc> jocs = sessio.createQuery(
                    "from Joc j where j.dataLlancament between :des and :fins "
                    + "order by j.dataLlancament", Joc.class)
                .setParameter("des", LocalDate.of(2017, 1, 1))
                .setParameter("fins", LocalDate.of(2017, 12, 31))
                .getResultList();

            Consola.mostra(jocs);
        } finally {
            Orm.tanca();
        }
    }
}
