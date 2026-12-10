public class Main {
    public static void main(String[] args) {
        System.out.println("--- Testing MyArrayList with Generics ---");
        
        MyList<String> stringList = new MyArrayList<>();
        stringList.add("Apple");
        stringList.add("Banana");
        stringList.add("Cherry");
        
        System.out.println("String at index 1: " + stringList.get(1));
        
        MyList<Integer> intList = new MyArrayList<>();
        intList.add(10);
        intList.add(20);
        
        System.out.println("Integer at index 0: " + intList.get(0));

        System.out.println("\n--- Testing MyLinkedList ---");
        MyList<String> linkedList = new MyLinkedList<>();
        linkedList.add("One");
        linkedList.add("Two");
        System.out.println("Linked List element 1: " + linkedList.get(1));

        System.out.println("\n--- Testing MyLinkedHashSet ---");
        MyLinkedHashSet<Integer> set = new MyLinkedHashSet<>();
        set.add(100);
        set.add(200);
        set.add(100);
        System.out.println("Set size (should be 2): " + set.size());

        System.out.println("\n--- Testing MyCache with Generics ---");
        MyCache<String, Integer> cache = new MyCache<>(3, 2000);
        
        cache.put("A", 1);
        cache.put("B", 2);
        cache.put("C", 3);
        cache.put("D", 4);
        
        System.out.println("Cache size (max 3): " + cache.size());
        System.out.println("Get 'A' (evicted): " + cache.get("A"));
        System.out.println("Get 'B' (Integer): " + cache.get("B"));
    }
}