package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Pas 4: el mateix mètode informe() funciona amb dues
 * implementacions diferents perquè només coneix la interfície.
 */
public class Pas4CanviarImplementacio {

    /** No sap si les dades són a MariaDB o a la memòria. */
    static void informe(String nom, JocDao dao) {
        System.out.println("== " + nom + " ==");
        System.out.println("  Jocs: " + dao.compta());
        System.out.println("  RPG: " + dao.perGenere("RPG").size());
        dao.tots().stream().limit(3).forEach(j ->
                System.out.println("  " + j.id() + " · " + j.titol()));
    }

    public static void main(String[] args) throws SQLException {
        informe("A la memòria", new JocDaoMemoria());

        try (Connection con = Connexio.obre()) {
            informe("A MariaDB", new JocDaoJdbc(con));
        }
    }
}
