package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

/**
 * Exercici 13 · JOIN FETCH contra càrrega mandrosa
 *
 * Tipus: Quantes sentències?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Quantes sentències SQL envia la versió A? I la B? Escriu-les.
 * 2. Quan s'envia el segon SELECT de la versió A?
 */
public class Exercici13 {

    public static void main(String[] args) {
        try {
            Consola.marca("VERSIÓ A");
            try (Session sessio = Orm.obreSessio()) {
                Estudi a = sessio.find(Estudi.class, 1);
                System.out.println(a.getNom() + " té " + a.getJocs().size() + " jocs");
            }

            Consola.marca("VERSIÓ B");
            try (Session sessio = Orm.obreSessio()) {
                Estudi b = sessio.createQuery(
                        "select e from Estudi e join fetch e.jocs where e.id = :id", Estudi.class)
                    .setParameter("id", 1)
                    .getSingleResult();
                System.out.println(b.getNom() + " té " + b.getJocs().size() + " jocs");
            }
        } finally {
            Orm.tanca();
        }
    }
}
