package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

import java.util.List;

/**
 * Exercici 7 · Només algunes columnes (projecció)
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu l'SQL. Quines columnes es llegeixen?
 * 2. Què conté cada Object[]? Quantes files hi ha?
 */
public class Exercici07 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            List<Object[]> files = sessio.createQuery(
                    "select j.titol, j.pegi from Joc j where j.pegi >= 16 "
                    + "order by j.pegi desc, j.titol", Object[].class)
                .getResultList();

            Consola.mostra(files);
        } finally {
            Orm.tanca();
        }
    }
}
