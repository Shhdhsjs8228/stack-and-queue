import java.util.Arrays;

public class MyDataStructures {
    public static class MyStack<T extends Comparable<? super T>> {
        private Object[] data;
        private int size;

        public MyStack(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
            data = new Object[capacity];
            size = 0;
        }

        public MyStack() {
            this(16);
        }

        private void grow() {
            int newCapacity = data.length * 2;
            Object[] next = new Object[newCapacity];
            System.arraycopy(data, 0, next, 0, size);
            data = next;
        }

        // O(1) amortized time. O(1) space.
        public void push(T value) {
            if (size == data.length) grow();
            data[size++] = value;
        }

        // O(1) time. O(1) space.
        @SuppressWarnings("unchecked")
        public T pop() {
            if (isEmpty()) throw new RuntimeException("Stack is empty");
            T val = (T) data[--size];
            data[size] = null;
            return val;
        }

        // O(1) time. O(1) space.
        @SuppressWarnings("unchecked")
        public T peek() {
            if (isEmpty()) throw new RuntimeException("Stack is empty");
            return (T) data[size - 1];
        }

        // Sort stack in ascending order (smallest on bottom, largest on top)
        // Time: O(n^2), Space: O(n)
        @SuppressWarnings("unchecked")
        public void sort() {
            MyStack<T> sorted = new MyStack<>(data.length);
            while (!isEmpty()) {
                T current = pop();
                while (!sorted.isEmpty() && sorted.peek().compareTo(current) > 0) {
                    push(sorted.pop());
                }
                sorted.push(current);
            }
            while (!sorted.isEmpty()) {
                push(sorted.pop());
            }
        }

        // Detailed sort process for report/demonstration
        @SuppressWarnings("unchecked")
        public void sortWithTrace() {
            System.out.println("=== Stack sort trace start ===");
            System.out.println("Initial stack=" + this);
            MyStack<T> sorted = new MyStack<>(data.length);
            int step = 0;
            while (!isEmpty()) {
                T current = pop();
                System.out.println("Step " + (++step) + ": pop current=" + current + ", stack=" + this + ", sorted=" + sorted);
                while (!sorted.isEmpty() && sorted.peek().compareTo(current) > 0) {
                    T moveBack = sorted.pop();
                    push(moveBack);
                    System.out.println("  move " + moveBack + " back to source, stack=" + this + ", sorted=" + sorted);
                }
                sorted.push(current);
                System.out.println("  push current to sorted, stack=" + this + ", sorted=" + sorted);
            }
            while (!sorted.isEmpty()) {
                push(sorted.pop());
                System.out.println("  restore from sorted, stack=" + this + ", sorted=" + sorted);
            }
            System.out.println("=== Stack sort trace end, result=" + this + " ===");
            System.out.println("Final time complexity: O(n^2), space O(n)");
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < size; i++) {
                sb.append(data[i]);
                if (i < size - 1) sb.append(", ");
            }
            sb.append("]");
            return sb.toString();
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }
    }

    public static class MyQueue<T extends Comparable<? super T>> {
        private Object[] data;
        private int head;
        private int tail;
        private int size;

        public MyQueue(int capacity) {
            if (capacity <= 0) throw new IllegalArgumentException("capacity > 0");
            data = new Object[capacity];
            head = 0;
            tail = 0;
            size = 0;
        }

        public MyQueue() {
            this(16);
        }

        private void grow() {
            int newCap = data.length * 2;
            Object[] newData = new Object[newCap];
            for (int i = 0; i < size; i++) {
                newData[i] = data[(head + i) % data.length];
            }
            data = newData;
            head = 0;
            tail = size;
        }

        // O(1) amortized time. O(1) space.
        public void enqueue(T value) {
            if (size == data.length) grow();
            data[tail] = value;
            tail = (tail + 1) % data.length;
            size++;
        }

        // O(1) time. O(1) space.
        @SuppressWarnings("unchecked")
        public T dequeue() {
            if (isEmpty()) throw new RuntimeException("Queue is empty");
            T val = (T) data[head];
            data[head] = null;
            head = (head + 1) % data.length;
            size--;
            return val;
        }

        // O(1) time. O(1) space.
        @SuppressWarnings("unchecked")
        public T peek() {
            if (isEmpty()) throw new RuntimeException("Queue is empty");
            return (T) data[head];
        }

        // Sort queue in ascending order (front is smallest)
        // Time: O(n log n) due to Arrays.sort on temporary array, Space: O(n)
        @SuppressWarnings("unchecked")
        public void sort() {
            if (size <= 1) return;
            T[] temp = (T[]) new Comparable[size];
            for (int i = 0; i < size; i++) {
                temp[i] = (T) dequeue();
            }
            Arrays.sort(temp);
            for (T value : temp) {
                enqueue(value);
            }
        }

        // Detailed sort process for report/demonstration
        @SuppressWarnings("unchecked")
        public void sortWithTrace() {
            System.out.println("=== Queue sort trace start ===");
            System.out.println("Initial queue=" + this);
            int count = size;
            T[] temp = (T[]) new Comparable[count];
            for (int i = 0; i < count; i++) {
                temp[i] = dequeue();
                System.out.println("  dequeue " + temp[i] + ", queue=" + this);
            }
            Arrays.sort(temp);
            System.out.println("  sorted temp=" + Arrays.toString(temp));
            for (int i = 0; i < count; i++) {
                enqueue(temp[i]);
                System.out.println("  enqueue " + temp[i] + ", queue=" + this);
            }
            System.out.println("=== Queue sort trace end, result=" + this + " ===");
            System.out.println("Final time complexity: O(n log n), space O(n)");
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < size; i++) {
                int idx = (head + i) % data.length;
                sb.append(data[idx]);
                if (i < size - 1) sb.append(", ");
            }
            sb.append("]");
            return sb.toString();
        }

        public boolean isEmpty() {
            return size == 0;
        }

        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.println("請輸入 Stack 的整數列表（以空格或逗號分隔）：");
        String stackInput = scanner.nextLine().trim();
        System.out.println("請輸入 Queue 的整數列表（以空格或逗號分隔）：");
        String queueInput = scanner.nextLine().trim();

        Integer[] stackValues = parseInts(stackInput);
        Integer[] queueValues = parseInts(queueInput);

        MyStack<Integer> stack = new MyStack<>();
        MyQueue<Integer> queue = new MyQueue<>();

        for (int v : stackValues) {
            stack.push(v);
        }
        for (int v : queueValues) {
            queue.enqueue(v);
        }

        System.out.println("\n=== Stack 排序前資料 ===");
        System.out.println(stack);
        long stackStart = System.nanoTime();
        stack.sortWithTrace();
        long stackEnd = System.nanoTime();
        System.out.printf("Stack 排序結果: %s\n", stack);
        System.out.printf("Stack 排序耗時: %.3f 毫秒\n", (stackEnd - stackStart) / 1_000_000.0);

        System.out.println("\n=== Queue 排序前資料 ===");
        System.out.println(queue);
        long queueStart = System.nanoTime();
        queue.sortWithTrace();
        long queueEnd = System.nanoTime();
        System.out.printf("Queue 排序結果: %s\n", queue);
        System.out.printf("Queue 排序耗時: %.3f 毫秒\n", (queueEnd - queueStart) / 1_000_000.0);

        scanner.close();
    }

    private static Integer[] parseInts(String input) {
        if (input == null || input.isEmpty()) {
            return new Integer[0];
        }
        String[] tokens = input.split("[\\s,]+");
        Integer[] result = new Integer[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            try {
                result[i] = Integer.parseInt(tokens[i].trim());
            } catch (NumberFormatException ex) {
                System.err.println("無法解析數字：" + tokens[i] + "，已轉為0");
                result[i] = 0;
            }
        }
        return result;
    }
}
