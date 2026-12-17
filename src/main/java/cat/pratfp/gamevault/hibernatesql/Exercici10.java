package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

/**
 * Exercici 10 · Mitjana de les ressenyes d'un joc
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Hi ha cap JOIN amb la taula joc?
 * 2. Quin valor retorna?
 */
public class Exercici10 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Double mitjana = sessio.createQuery(
                    "select avg(r.nota) from Ressenya r where r.joc.id = :id", Double.class)
                .setParameter("id", 8)
                .getSingleResult();

            Consola.mostra(mitjana);
        } finally {
            Orm.tanca();
        }
    }
}
