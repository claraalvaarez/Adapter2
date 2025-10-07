import java.util.List;


public interface MusicSource {
    List<Track> search(String query);
    String getSourceName();
}
