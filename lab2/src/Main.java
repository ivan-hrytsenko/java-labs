public class Main {
    public static void main(String[] args) {
        System.out.println("--- Testing MyArrayList ---");
        MyList list = new MyArrayList();
        
        list.add("A");
        list.add("B");
        list.add("C");
        list.add(1, "X");
        
        System.out.println("Size: " + list.size());
        System.out.println("Index of 'C': " + list.indexOf("C"));
        
        list.remove(0);
        
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();


        System.out.println("--- Testing MyLinkedHashSet ---");
        MyLinkedHashSet set = new MyLinkedHashSet();
        set.add("One");
        set.add("Two");
        set.add("One");
        set.add("Three");
        
        System.out.println("Set size: " + set.size());
        System.out.println("Contains 'Two': " + set.contains("Two"));
        
        Object[] setArray = set.toArray();
        for (Object o : setArray) {
            System.out.print(o + " ");
        }
        System.out.println();
        
        
        System.out.println("--- Testing MyCache ---");
        MyCache cache = new MyCache(3, 2000);
        
        cache.put("A", "Apple");
        cache.put("B", "Banana");
        cache.put("C", "Cherry");
        System.out.println("Cache size after 3 adds: " + cache.size());

        cache.put("D", "Date");
        System.out.println("Cache size after 4th add (should evict 'A'): " + cache.size());
        System.out.println("Get 'A' (should be null): " + cache.get("A"));

        try {
            cache.put(null, "Test");
        } catch (NullPointerException e) {
            System.out.println("Caught NPE for null key");
        }

        System.out.println("Get 'B' (before expiry): " + cache.get("B"));
        
        try {
            Thread.sleep(2100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("Get 'B' (after expiry, should be null): " + cache.get("B"));
    }
}