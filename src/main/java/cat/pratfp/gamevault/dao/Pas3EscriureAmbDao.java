package cat.pratfp.gamevault.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;

/**
 * Pas 3: alta, canvi i baixa amb el DAO. El joc de prova s'esborra al
 * final, i per això es pot executar tantes vegades com vulguis.
 */
public class Pas3EscriureAmbDao {

    public static void main(String[] args) throws SQLException {
        try (Connection con = Connexio.obre()) {
            JocDao dao = new JocDaoJdbc(con);
            System.out.println("Abans: " + dao.compta() + " jocs");

            // Alta: el joc arriba sense id i torna amb id
            Joc nou = Joc.nou("Prat Kart", "Curses",
                    LocalDate.of(2027, 3, 1), 3, 1);
            Joc desat = dao.insereix(nou);
            System.out.println("Alta: id " + desat.id() + " · "
                    + desat.titol());

            // Canvi: un record no es modifica, se'n fa un de nou
            Joc canviat = new Joc(desat.id(), "Prat Kart Deluxe",
                    desat.genere(), desat.dataLlancament(), 7,
                    desat.estudiId());
            System.out.println("Canvi fet? " + dao.actualitza(canviat));
            System.out.println("Ara és: "
                    + dao.perId(desat.id()).orElseThrow());

            // Baixa
            System.out.println("Esborrat? " + dao.esborra(desat.id()));
            System.out.println("Esborrat un altre cop? "
                    + dao.esborra(desat.id()));
            System.out.println("Després: " + dao.compta() + " jocs");

            // Un error de la BD arriba com a DaoException
            try {
                dao.insereix(Joc.nou("Joc fantasma", "RPG", null, 12, 999));
            } catch (DaoException e) {
                System.out.println("Error controlat: " + e.getMessage());
                System.out.println("  Causa: "
                        + e.getCause().getMessage().lines().findFirst()
                        .orElse(""));
            }
        }
    }
}
