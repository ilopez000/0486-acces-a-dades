package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;

/**
 * Exercici 1 · Buscar un jugador per la clau primària
 *
 * Tipus: Quin SQL genera?
 *
 * Primer respon al paper o a la web; després executa'l i compara.
 *
 * 1. Escriu la sentència SQL que envia Hibernate a la base de dades.
 * 2. Què surt per pantalla?
 */
public class Exercici01 {

    public static void main(String[] args) {
        try (Session sessio = Orm.obreSessio()) {
            Jugador jugador = sessio.find(Jugador.class, 3);
            System.out.println(jugador);
        } finally {
            Orm.tanca();
        }
    }
}
