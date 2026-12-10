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
    }
}