package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 12 · De l'SQL a l'HQL: un JOIN explícit
 *
 * Tipus: Escriu l'HQL
 *
 * SQL que vols aconseguir:
 *
 *     select j.titol, e.nom
 *     from joc j
 *     join estudi e on e.id = j.estudi_id
 *     where e.any_fundacio < 2000
 *     order by e.nom, j.titol;
 *
 * 1. Escriu l'HQL (amb un join explícit) i el codi Java.
 * 2. Quantes files retorna?
 */
public class Exercici12 {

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
