import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class CSLinkedList<E> extends AbstractList<E> {

    //helper method for LL3
    public boolean addIfAbsent(E item) {
        /*traverses through the linked list and if it catches a duplicate returns false
        otherwise returns true and adds item to the list*/
        Node<E> current = head;
        while (current != null) {
            if (current.data == item) {
                return false;
            }
            current = current.next;// moves on to the next node
        }
        add(item);
        return true;
    }

    //method to help out with LL5 which is recently contacted
    public void moveToFront(E item) {
        Node<E> current = head; // traverses through the list and if data = item removes it and adds to the front
        while (current != null) {
            if (current.data == item) {
                remove(item);
                add(0, item);
            }
            current = current.next;
        }
    }

    public boolean addAfter(E target, E newItem) {
        //traverses through the linked list
        Node<E> current = head;
        while (current != null) {
            if (current.data == target) {  // when target is located  we store the index of target in temp
                int temp = indexOf(target);
                add(temp + 1, newItem); // now we add new item to the index after temp
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public void addInOrder(E item, Comparator<E> cmp) {
        Node<E> current = head;
        while (current.next != null && cmp.compare(current.next.data, item) < 0) {
            current = current.next;
        }
        Node<E> newNode = new Node<>(item, current.next);
        current.next = newNode;
    }
    //Helper method to help convert time to minutes so the code can compare the times in the driver
    public static int timeToMinutes(String time) {
        String[] part1 = time.split(" ", 3); // splits the time the AM/PM and the event taking place
        String[] part2 = part1[0].split(":");// splits the hour and minutes
        int hour = Integer.parseInt(part2[0]);// turns the first digit before the colon into an integer
        int minute = Integer.parseInt(part2[1]);//turns the number after the colon into an integer
        String ampm = part1[1];
        if (ampm.equalsIgnoreCase("PM") && hour != 12) hour += 12;
        if (ampm.equalsIgnoreCase("AM") && hour == 12) hour = 0;
        return hour * 60 + minute;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");

        Node<E> current = head.next;
        while (current != null) {
            result.append(current.data);
            if (current.next != null) {
                result.append(", "); // Separate two elements with a comma
            }
            current = current.next;
        }
        result.append("]");
        return result.toString();
    }
//Helper method for LL9
    public boolean removeFirstOccurrence(E item) {
        //traverse through the list and if it finds a duplicate it removes it from the list
        Node<E> current = head;
        while (current.next != null){
            if (current.data == item) {
                remove(item);
                return true;
            }
        current = current.next;
    }
        return false;
    }


    public CSLinkedList<E> copy(){
        CSLinkedList<E> newList = new CSLinkedList<>(); //creates a new list and iterates and copies the elements into the new list
    Node<E> current = head.next;
    Node<E> copy = newList.head;
    while (current != null){
        newList.add(current.data);
        current = current.next;
    }
    return newList;
    }




    private static final class Node<E> {
        E data;
        Node<E> next;

        Node(E d, Node<E> n) {
            data = d;
            next = n;
        }
    }

    private final Node<E> head;
    private Node<E> tail;
    private int size;

    public CSLinkedList() {
        head = new Node<>(null, null);
        tail = null;
        size = 0;
    }

    @Override
    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void checkElementIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("index=" + index + ", size=" + size);
    }

    private Node<E> nodeAt(int index) {
        checkElementIndex(index);
        Node<E> cur = head.next;
        for (int i = 0; i < index; i++) cur = cur.next;
        return cur;
    }


    @Override
    public boolean add(E e) {
        Node<E> n = new Node<>(e, null);
        if (size == 0) {
            head.next = n;
            tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
        modCount++;
        return true;
    }

    @Override
    public void add(int index, E e) {
        checkPositionIndex(index);
        Node<E> prev = (index == 0) ? head : nodeAt(index - 1);
        Node<E> n = new Node<>(e, prev.next);
        prev.next = n;
        if (index == size) tail = n;
        size++;
        modCount++;
    }

    @Override
    public E get(int index) {
        return nodeAt(index).data;
    }

    @Override
    public E set(int index, E e) {
        Node<E> n = nodeAt(index);
        E old = n.data;
        n.data = e;
        return old;
    }

    @Override
    public E remove(int index) {
        checkElementIndex(index);
        Node<E> prev = (index == 0) ? head : nodeAt(index - 1);
        Node<E> target = prev.next;
        prev.next = target.next;
        if (target == tail) {
            tail = (prev == head && prev.next == null) ? null : prev;
        }
        size--;
        modCount++;
        return target.data;
    }

    @Override
    public int indexOf(Object o) {
        int i = 0;
        for (Node<E> cur = head.next; cur != null; cur = cur.next, i++) {
            if (o == null ? cur.data == null : o.equals(cur.data)) return i;
        }
        return -1;
    }

    @Override
    public void clear() {
        head.next = null;
        tail = null;
        size = 0;
        modCount++;
    }

    @Override
    public Iterator<E> iterator() {
        return new Itr();
    }

    private final class Itr implements Iterator<E> {
        private Node<E> prev = head;
        private Node<E> cursor = head.next;
        private Node<E> lastPrev = null;
        private Node<E> lastRet = null;
        private int expectedMod = modCount;

        @Override
        public boolean hasNext() {
            return cursor != null;
        }

        @Override
        public E next() {
            checkForComod();
            if (cursor == null) throw new NoSuchElementException();
            lastPrev = prev;
            lastRet = cursor;
            prev = cursor;
            cursor = cursor.next;
            return lastRet.data;
        }

        @Override
        public void remove() {
            checkForComod();
            if (lastRet == null) throw new IllegalStateException();
            lastPrev.next = lastRet.next;
            if (lastRet == tail) {
                tail = (lastPrev == head && lastPrev.next == null) ? null : lastPrev;
            }
            size--;
            modCount++;
            expectedMod++;
            lastRet = null;
        }

        private void checkForComod() {
            if (expectedMod != modCount) throw new ConcurrentModificationException();
        }
    }
}

