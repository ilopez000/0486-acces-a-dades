package cat.pratfp.gamevault.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/** Un sol lloc on es configura Hibernate (com la classe Connexio de JDBC). */
public final class Orm {

    private static final SessionFactory FABRICA = creaFabrica();

    private Orm() { }

    private static SessionFactory creaFabrica() {
        // Amaga els missatges interns de Hibernate: així només veiem el SQL
        System.setProperty("org.jboss.logging.provider", "slf4j");

        return new Configuration()
                .addAnnotatedClass(Estudi.class)
                .setProperty("hibernate.connection.url",
                        "jdbc:mariadb://localhost:3306/gamevault_proves")
                .setProperty("hibernate.connection.username", "dam2")
                .setProperty("hibernate.connection.password", "dam2pass")
                .setProperty("hibernate.show_sql", "true")
                .setProperty("hibernate.format_sql", "true")
                .buildSessionFactory();
    }

    /** Obre una sessió nova. Qui la demana l'ha de tancar. */
    public static Session obreSessio() {
        return FABRICA.openSession();
    }

    /** Es crida al final del programa. */
    public static void tanca() {
        FABRICA.close();
    }
}
