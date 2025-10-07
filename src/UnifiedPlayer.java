import java.util.ArrayList;
import java.util.List;

public class UnifiedPlayer {
    private final List<MusicSource> sources = new ArrayList<>();

    public void register(MusicSource s) { sources.add(s); }

    // Devuelve la primera coincidencia exacta (por título y artista) buscando en todas las fuentes
    public Track find(String title, String artist) {
        for (MusicSource s : sources) {
            for (Track t : s.search(title)) {
                if (t.title().equalsIgnoreCase(title) && t.artist().equalsIgnoreCase(artist)) {
                    return t;
                }
            }
        }
        return null;
    }
}

