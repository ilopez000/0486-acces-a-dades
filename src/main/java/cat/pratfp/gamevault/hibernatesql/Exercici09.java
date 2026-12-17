package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 9 · De l'SQL a l'HQL: agrupar
 *
 * Tipus: Escriu l'HQL
 *
 * SQL que vols aconseguir:
 *
 *     select genere, count(*)
 *     from joc
 *     group by genere
 *     having count(*) >= 3
 *     order by count(*) desc;
 *
 * 1. Escriu la consulta HQL que fa el mateix i el codi Java per executar-la.
 * 2. Quin tipus té cada fila del resultat?
 */
public class Exercici09 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            // TODO: canvia List.of() per la teva consulta:
            //       sessio.createQuery("...", ???.class).getResultList()
            List<?> files = List.of();

            Consola.mostra(files);
        } finally {
            Orm.tanca();
        }
    }
}
