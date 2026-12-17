package cat.pratfp.gamevault.hibernatesql;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Deixa la base de dades gamevault_proves com al principi.
 *
 * Executa'l abans de començar i cada vegada que facis els exercicis 15 a 19,
 * que modifiquen dades. Fa el mateix que executar sql/01_gamevault_proves.sql
 * a DBeaver: ESBORRA gamevault_proves i la torna a crear.
 */
public class ReiniciaDades {

    public static void main(String[] args) throws IOException, SQLException {
        String script = Files.readString(Path.of("sql", "01_gamevault_proves.sql"));

        // allowMultiQueries: permet enviar totes les sentències del fitxer de cop
        String url = "jdbc:mariadb://localhost:3306/?allowMultiQueries=true";
        try (Connection con = DriverManager.getConnection(url, "dam2", "dam2pass");
             Statement st = con.createStatement()) {

            st.execute(script);
            while (st.getMoreResults() || st.getUpdateCount() != -1) {
                // passem per tots els resultats: si una sentència falla, aquí salta l'error
            }

            try (ResultSet rs = st.executeQuery("""
                    SELECT (SELECT COUNT(*) FROM gamevault_proves.joc),
                           (SELECT COUNT(*) FROM gamevault_proves.jugador),
                           (SELECT COUNT(*) FROM gamevault_proves.ressenya)""")) {
                rs.next();
                System.out.println("Base de dades a punt: " + rs.getInt(1) + " jocs, "
                        + rs.getInt(2) + " jugadors i " + rs.getInt(3) + " ressenyes.");
            }
        }
    }
}
