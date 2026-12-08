package cat.pratfp.gamevault.receptaorm.repte;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * REPTE: ara funciona amb JDBC. Aplica la recepta i fes que funcioni
 * amb Hibernate (TODO PAS 6). La sortida ha de ser la mateixa.
 */
public class ProgramaJugadors {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Connexio.obre()) {
            JugadorDao dao = new JugadorDaoJdbc(con);

            System.out.println("1) Jugadors: " + dao.tots().size());
            System.out.println("2) pixelmarta: "
                    + dao.perNick("pixelmarta").orElseThrow());
            System.out.println("   ningu existeix? "
                    + dao.perNick("ningu").isPresent());

            Jugador nou = new Jugador("dam2_prat", "dam2@example.com",
                    LocalDate.of(2026, 12, 9), "El Prat de Llobregat");
            dao.insereix(nou);
            System.out.println("3) Alta: " + nou);

            System.out.println("4) Esborrat? " + dao.esborra(nou.getId())
                    + " · Un altre cop? " + dao.esborra(nou.getId()));
        }
    }
}
