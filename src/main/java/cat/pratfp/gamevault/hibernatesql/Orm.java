package cat.pratfp.gamevault.hibernatesql;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/** Un sol lloc on es configura Hibernate, amb les quatre entitats dels exercicis. */
public final class Orm {

    /** N'hi ha una de sola. Es crea la primera vegada que algú demana una sessió. */
    private static SessionFactory fabrica;

    private Orm() { }

    private static SessionFactory creaFabrica() {
        // Amaga els missatges interns de Hibernate: així només veiem l'SQL
        System.setProperty("org.jboss.logging.provider", "slf4j");

        return new Configuration()
                .addAnnotatedClass(Estudi.class)
                .addAnnotatedClass(Joc.class)
                .addAnnotatedClass(Jugador.class)
                .addAnnotatedClass(Ressenya.class)
                .setProperty("hibernate.connection.url",
                        "jdbc:mariadb://localhost:3306/gamevault_proves")
                .setProperty("hibernate.connection.username", "dam2")
                .setProperty("hibernate.connection.password", "dam2pass")
                .setProperty("hibernate.show_sql", "true")    // escriu l'SQL a la consola
                .setProperty("hibernate.format_sql", "true")  // amb salts de línia
                .buildSessionFactory();
    }

    /** Obre una sessió nova. Qui la demana l'ha de tancar. */
    public static Session obreSessio() {
        if (fabrica == null) {
            fabrica = creaFabrica();
        }
        return fabrica.openSession();
    }

    /** Es crida al final del programa. */
    public static void tanca() {
        if (fabrica != null) {
            fabrica.close();
        }
    }
}
