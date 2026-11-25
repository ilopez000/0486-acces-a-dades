package cat.pratfp.gamevault.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

/**
 * Una altra implementació del mateix contracte: els jocs viuen en un
 * mapa a la memòria. Va bé per fer proves sense base de dades.
 */
public class JocDaoMemoria implements JocDao {

    private final Map<Integer, Joc> jocs = new TreeMap<>();
    private int seguentId = 1;

    /** Comença amb tres jocs d'exemple. */
    public JocDaoMemoria() {
        insereix(Joc.nou("Hades", "Roguelike",
                LocalDate.of(2020, 9, 17), 12, 1));
        insereix(Joc.nou("Stardew Valley", "Simulació",
                LocalDate.of(2016, 2, 26), 7, 1));
        insereix(Joc.nou("Elden Ring", "RPG",
                LocalDate.of(2022, 2, 25), 16, 1));
    }

    @Override
    public List<Joc> tots() {
        return new ArrayList<>(jocs.values());
    }

    @Override
    public Optional<Joc> perId(int id) {
        return Optional.ofNullable(jocs.get(id));
    }

    @Override
    public List<Joc> perGenere(String genere) {
        return jocs.values().stream()
                .filter(j -> j.genere().equals(genere))
                .toList();
    }

    @Override
    public int compta() {
        return jocs.size();
    }

    @Override
    public Joc insereix(Joc joc) {
        Joc desat = joc.ambId(seguentId++);
        jocs.put(desat.id(), desat);
        return desat;
    }

    @Override
    public boolean actualitza(Joc joc) {
        if (!jocs.containsKey(joc.id())) {
            return false;
        }
        jocs.put(joc.id(), joc);
        return true;
    }

    @Override
    public boolean esborra(int id) {
        return jocs.remove(id) != null;
    }
}
