public class DoublyLinkedList {

    private Node head;
    private Node tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }

    // Перевірка порожності
    public boolean isEmpty() {
        return head == null;
    }

    // Додавання елемента в кінець
    public boolean add(String data) {

        Node newNode = new Node(data);

        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        }
        else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        return true;
    }

    // Видалення елемента
    public String remove(String data) {

        if (isEmpty()) {
            throw new RuntimeException("Список порожній!");
        }

        Node current = head;

        while (current != null) {

            if (current.data.equals(data)) {

                // Якщо елемент один у списку
                if (head == tail) {
                    head = null;
                    tail = null;
                }

                // Якщо видаляється перший елемент
                else if (current == head) {
                    head = head.next;
                    head.prev = null;
                }

                // Якщо видаляється останній елемент
                else if (current == tail) {
                    tail = tail.prev;
                    tail.next = null;
                }

                // Якщо елемент у середині
                else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }

                return current.data;
            }

            current = current.next;
        }

        throw new RuntimeException("Елемент не знайдено!");
    }

    // Виведення списку
    public void printList() {

        if (isEmpty()) {
            System.out.println("Список порожній!");
            return;
        }

        System.out.println("Вміст списку:");

        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}