package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 3 · Buscar per una part del títol (LIKE)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL que s'envia a MariaDB.
 * 2. Quins jocs retorna?
 * 3. Hi ha alguna diferència si el dialecte és el de MySQL?
 */
public class Exercici03 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Joc> jocs = sessio.createQuery(
                    "from Joc j where j.titol like :text", Joc.class)
                .setParameter("text", "%Zelda%")
                .getResultList();

            Consola.mostra(jocs);
        } finally {
            Orm.tanca();
        }
    }
}
