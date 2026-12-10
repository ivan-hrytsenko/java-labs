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
    }
}