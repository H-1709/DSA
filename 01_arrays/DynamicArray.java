
public class DynamicArray {

    private int[] array;
    private int size;
    private int capacity;

    // 1. Initialization
    public DynamicArray(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }

        this.capacity = capacity;
        this.size = 0;
        this.array = new int[capacity];
    }

    // 2. Resize
    private void resize() {
        capacity = capacity * 2;

        int[] newArray = new int[capacity];

        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }

        array = newArray;
    }

    // 3. Append (Add)
    public void append(int value) {
        if (size == capacity) {
            resize();
        }

        array[size] = value;
        size++;
    }

    // 4. Get
    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        return array[index];
    }

    // 5. Insert
    public void insert(int index, int value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (size == capacity) {
            resize();
        }

        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }

        array[index] = value;
        size++;
    }

    // 6. Delete
    public void delete(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }

        size--;
        array[size] = 0;
    }

    // 7. Reverse
    public void reverse() {
        int start = 0;
        int end = size - 1;

        while (start < end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;

            start++;
            end--;
        }
    }

    // 8. Display
    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }

        System.out.println();
    }

    // Testing
    public static void main(String[] args) {

        DynamicArray arr = new DynamicArray(2);

        arr.append(10);
        arr.append(20);
        arr.append(30);

        System.out.print("Original: ");
        arr.display();

        arr.insert(1, 15);
        System.out.print("After Insert: ");
        arr.display();

        arr.delete(2);
        System.out.print("After Delete: ");
        arr.display();

        arr.reverse();
        System.out.print("After Reverse: ");
        arr.display();

        System.out.println("Element at index 1: " + arr.get(1));
    }
}
