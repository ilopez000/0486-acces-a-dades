package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.sql.SQLException;

/** Pas 2: el mateix que el pas 1, però demanant-ho al DAO. */
public class Pas2LlegirAmbDao {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Connexio.obre()) {
            JocDao dao = new JocDaoJdbc(con);

            System.out.println("Jocs al catàleg: " + dao.compta());

            System.out.println("Jocs de RPG:");
            for (Joc j : dao.perGenere("RPG")) {
                System.out.println("  " + j.id() + " · " + j.titol()
                        + " (PEGI " + j.pegi() + ")");
            }

            dao.perId(4).ifPresent(j -> System.out.println("Fitxa: "
                    + j.id() + " · " + j.titol() + " (" + j.genere()
                    + ", PEGI " + j.pegi() + ", " + j.dataLlancament()
                    + ")"));

            System.out.println("Existeix el joc 999? "
                    + dao.perId(999).isPresent());
        }
    }
}
