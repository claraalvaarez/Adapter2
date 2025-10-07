import java.util.List;

public class LocalFilesAdapter implements MusicSource {
    @Override
    public List<Track> search(String query) {
        String q = query.toLowerCase();
        if (q.contains("disobey")) {
            return List.of(new Track("fs:1","Disobey anthem","Disobey",180_000));
        }
        if (q.contains("contacto")) {
            return List.of(new Track("fs:2","Contacto","John Pollon",175_000));
        }
        return List.of();
    }
    @Override public String getSourceName() { return "LocalFiles"; }
}


