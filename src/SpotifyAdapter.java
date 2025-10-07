import java.util.List;

public class SpotifyAdapter implements MusicSource {
    @Override
    public List<Track> search(String query) {
        String q = query.toLowerCase();
        if (q.contains("superestrella")) {
            return List.of(new Track("sp:1","Superestrella","Aitana",200_000));
        }
        return List.of();
    }
    @Override public String getSourceName() { return "Spotify"; }
}

