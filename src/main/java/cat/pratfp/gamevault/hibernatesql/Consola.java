package cat.pratfp.gamevault.hibernatesql;

import java.util.Arrays;
import java.util.List;

/** Ajuda per escriure els resultats. No té res a veure amb Hibernate. */
public final class Consola {

    private Consola() { }

    /** Escriu quants resultats hi ha i, a sota, un per línia. */
    public static void mostra(List<?> resultats) {
        System.out.println("\n>>> " + resultats.size() + " resultat(s)");
        for (Object r : resultats) {
            // Una fila amb diverses columnes arriba com un array
            System.out.println("    " + (r instanceof Object[] fila ? Arrays.toString(fila) : r));
        }
    }

    /** Escriu un sol valor. */
    public static void mostra(Object valor) {
        System.out.println("\n>>> " + valor);
    }

    /** Escriu per on va el programa, per saber en quin moment surt cada sentència SQL. */
    public static void marca(String text) {
        System.out.println("\n--- " + text + " ---");
    }
}
