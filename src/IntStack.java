public class IntStack {

    private int[] stack;
    private int size;
    private int top;

    public IntStack(int capacity) {
        stack = new int[capacity];
        size = 0;
        top = -1;
    }

    // Перевірка переповнення
    public boolean isFull() {
        return size == stack.length;
    }

    // Перевірка порожності
    public boolean isEmpty() {
        return size == 0;
    }

    // Додавання елемента
    public boolean push(int value) {

        if (isFull()) {
            System.out.println("Стек переповнений!");
            return false;
        }

        stack[++top] = value;
        size++;

        return true;
    }

    // Видалення елемента
    public int pop() {

        if (isEmpty()) {
            throw new RuntimeException("Стек порожній!");
        }

        int value = stack[top];

        top--;
        size--;

        return value;
    }

    // Виведення стеку
    public void printStack() {

        if (isEmpty()) {
            System.out.println("Стек порожній!");
            return;
        }

        System.out.println("Вміст стеку:");

        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
}