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
    }
}