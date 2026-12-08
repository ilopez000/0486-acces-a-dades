package cat.pratfp.gamevault.receptaorm.repte;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/** Configura Hibernate i obre sessions. */
public final class Orm {

    private static final SessionFactory FABRICA = creaFabrica();

    private Orm() { }

    private static SessionFactory creaFabrica() {
        System.setProperty("org.jboss.logging.provider", "slf4j");

        return new Configuration()
                // TODO PAS 3: registra aquí l'entitat Jugador
                .setProperty("hibernate.connection.url",
                        "jdbc:mariadb://localhost:3306/gamevault_proves")
                .setProperty("hibernate.connection.username", "dam2")
                .setProperty("hibernate.connection.password", "dam2pass")
                .setProperty("hibernate.show_sql", "true")
                .buildSessionFactory();
    }

    public static Session obreSessio() {
        return FABRICA.openSession();
    }

    public static void tanca() {
        FABRICA.close();
    }
}
