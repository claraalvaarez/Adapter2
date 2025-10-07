import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UnifiedPlayer player = new UnifiedPlayer();
        player.register(new LocalFilesAdapter());
        player.register(new SpotifyAdapter());
        player.register(new GoogleDriveAdapter());

        List<Track> nochentera = new ArrayList<>();
        nochentera.add(player.find("Superestrella", "Aitana"));
        nochentera.add(player.find("Disobey anthem", "Disobey"));
        nochentera.add(player.find("Yo perreo sola", "Bad Bunny"));
        nochentera.add(player.find("Contacto", "John Pollon"));

        System.out.println("Playlist: Nochentera");
        for (int i = 0; i < nochentera.size(); i++) {
            Track t = nochentera.get(i);
            if (t == null) continue; // por si faltara alguna (no debería)
            System.out.printf("%d. %s — %s (%ds)%n",
                    i + 1, t.title(), t.artist(), t.durationMs() / 1000);
        }
    }
}
