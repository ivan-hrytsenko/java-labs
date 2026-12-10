public class MyCache {
    private class Entry {
        Object key;
        Object value;
        long creationTime;

        Entry(Object key, Object value, long creationTime) {
            this.key = key;
            this.value = value;
            this.creationTime = creationTime;
        }
    }

    private MyLinkedList entries;
    private int maxSize;
    private long timeToLive;

    public MyCache(int maxSize, long timeToLiveMillis) {
        this.entries = new MyLinkedList();
        this.maxSize = maxSize;
        this.timeToLive = timeToLiveMillis;
    }

    public void put(Object key, Object value) {
        if (key == null || value == null) {
            throw new NullPointerException("Keys and values must not be null");
        }

        int existingIndex = findIndex(key);
        if (existingIndex != -1) {
            Entry existing = (Entry) entries.get(existingIndex);
            existing.value = value;
            existing.creationTime = System.currentTimeMillis();
            return;
        }

        if (entries.size() >= maxSize) {
            entries.remove(0);
        }

        entries.add(new Entry(key, value, System.currentTimeMillis()));
    }

    public Object get(Object key) {
        if (key == null) {
            throw new NullPointerException("Key must not be null");
        }

        int index = findIndex(key);
        if (index != -1) {
            Entry entry = (Entry) entries.get(index);
            if (System.currentTimeMillis() - entry.creationTime > timeToLive) {
                entries.remove(index);
                return null;
            }
            return entry.value;
        }
        return null;
    }

    public void remove(Object key) {
        int index = findIndex(key);
        if (index != -1) {
            entries.remove(index);
        }
    }

    public int size() {
        return entries.size();
    }

    private int findIndex(Object key) {
        for (int i = 0; i < entries.size(); i++) {
            Entry current = (Entry) entries.get(i);
            if (current.key.equals(key)) {
                return i;
            }
        }
        return -1;
    }
}