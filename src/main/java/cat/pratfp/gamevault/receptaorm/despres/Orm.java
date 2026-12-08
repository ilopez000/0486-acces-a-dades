package cat.pratfp.gamevault.receptaorm.despres;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/** DESPRÉS: substitueix Connexio. Configura Hibernate i obre sessions. */
public final class Orm {

    private static final SessionFactory FABRICA = creaFabrica();

    private Orm() { }

    private static SessionFactory creaFabrica() {
        // Amaga els missatges interns de Hibernate: només veurem el SQL
        System.setProperty("org.jboss.logging.provider", "slf4j");

        return new Configuration()
                .addAnnotatedClass(Joc.class)
                .setProperty("hibernate.connection.url",
                        "jdbc:mariadb://localhost:3306/gamevault_proves")
                .setProperty("hibernate.connection.username", "dam2")
                .setProperty("hibernate.connection.password", "dam2pass")
                .setProperty("hibernate.show_sql", "true")
                .buildSessionFactory();
    }

    /** Obre una sessió nova (fa el paper de la Connection). */
    public static Session obreSessio() {
        return FABRICA.openSession();
    }

    /** Es crida una sola vegada, al final del programa. */
    public static void tanca() {
        FABRICA.close();
    }
}
