import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;

public class TagReport implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<String, Integer> tags;

    public TagReport() {
        this.tags = new TreeMap<>();
    }

    public void addTag(String tag) {
        tags.put(tag, tags.getOrDefault(tag, 0) + 1);
    }

    public Map<String, Integer> getTags() {
        return tags;
    }
}