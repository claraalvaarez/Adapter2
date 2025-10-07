import java.util.List;

public class GoogleDriveAdapter implements MusicSource {
    @Override
    public List<Track> search(String query) {
        String q = query.toLowerCase();
        if (q.contains("yo perreo sola")) {
            return List.of(new Track("gd:1","Yo perreo sola","Bad Bunny",190_000));
        }
        return List.of();
    }
    @Override public String getSourceName() { return "GoogleDrive"; }
}

