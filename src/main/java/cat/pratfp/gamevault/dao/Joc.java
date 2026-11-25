package cat.pratfp.gamevault.dao;

import java.time.LocalDate;

/**
 * Un joc del catàleg: una fila de la taula joc convertida en objecte.
 * L'id és null mentre el joc encara no s'ha desat a la base de dades.
 */
public record Joc(Integer id, String titol, String genere,
                  LocalDate dataLlancament, Integer pegi, int estudiId) {

    public Joc {
        if (titol == null || titol.isBlank()) {
            throw new IllegalArgumentException("El títol és obligatori");
        }
    }

    /** Un joc nou, encara sense id. */
    public static Joc nou(String titol, String genere,
                          LocalDate dataLlancament, Integer pegi,
                          int estudiId) {
        return new Joc(null, titol, genere, dataLlancament, pegi,
                estudiId);
    }

    /** El mateix joc amb l'id que li ha donat la base de dades. */
    public Joc ambId(int nouId) {
        return new Joc(nouId, titol, genere, dataLlancament, pegi,
                estudiId);
    }
}
