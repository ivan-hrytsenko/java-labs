public class MyLinkedHashSet<E> {
    private MyLinkedList<E> list;

    public MyLinkedHashSet() {
        this.list = new MyLinkedList<>();
    }

    public boolean add(E e) {
        if (list.indexOf(e) == -1) {
            list.add(e);
            return true;
        }
        return false;
    }

    public boolean remove(Object o) {
        int index = list.indexOf(o);
        if (index != -1) {
            list.remove(index);
            return true;
        }
        return false;
    }

    public boolean contains(Object o) {
        return list.indexOf(o) != -1;
    }

    public int size() {
        return list.size();
    }

    public Object[] toArray() {
        return list.toArray();
    }
}