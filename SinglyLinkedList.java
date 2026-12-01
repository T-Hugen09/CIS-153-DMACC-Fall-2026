public class SinglyLinkedList {
    private static class Node {
        Product data;
        Node next;

        Node(Product data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public void add(Product product) {
        Node newNode = new Node(product);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public boolean removeBySku(String sku) {
        if (head == null) return false;
        if (head.data.getSku().equals(sku)) {
            head = head.next;
            size--;
            return true;
        }
        Node current = head;
        while (current.next != null) {
            if (current.next.data.getSku().equals(sku)) {
                current.next = current.next.next;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public Product[] toArray() {
        Product[] array = new Product[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            array[i++] = current.data;
            current = current.next;
        }
        return array;
    }

    public int size() { return size; }
}