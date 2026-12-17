package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 14 · Paginació
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Quina clàusula de MySQL/MariaDB fa la paginació i quins valors hi van?
 * 2. Quins jocs surten?
 */
public class Exercici14 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Joc> pagina = sessio.createQuery("from Joc j order by j.titol", Joc.class)
                .setFirstResult(10)
                .setMaxResults(5)
                .getResultList();

            Consola.mostra(pagina);
        } finally {
            Orm.tanca();
        }
    }
}
