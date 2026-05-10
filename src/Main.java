public class Main {

    public static void main(String[] args) {

        // ==============================
        // ПЕРШИЙ РІВЕНЬ — СТЕК
        // ==============================

        System.out.println("===== СТЕК =====\n");

        IntStack stack = new IntStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        stack.printStack();

        System.out.println("\nВидалено елемент: " + stack.pop());
        System.out.println("Видалено елемент: " + stack.pop());

        System.out.println();
        stack.printStack();


        // ==========================================
        // ДРУГИЙ РІВЕНЬ — ДВОСПРЯМОВАНИЙ СПИСОК
        // ==========================================

        System.out.println("\n===== ДВОСПРЯМОВАНИЙ СПИСОК =====\n");

        DoublyLinkedList list = new DoublyLinkedList();

        // HEX-значення
        list.add("1A");
        list.add("FF");
        list.add("2B7");
        list.add("ABC");

        list.printList();

        System.out.println("\nВидалено елемент: " + list.remove("FF"));
        System.out.println("Видалено елемент: " + list.remove("ABC"));

        System.out.println();
        list.printList();
    }
}