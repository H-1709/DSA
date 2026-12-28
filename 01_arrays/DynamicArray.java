
public class DynamicArray {

    private int[] array;
    private int size;
    private int capacity;

    // 1. Initialization
    public DynamicArray(int capacity) {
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

    // 3. Append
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

    // Testing
    public static void main(String[] args) {

        DynamicArray arr = new DynamicArray(2);

        arr.append(10);
        arr.append(20);
        arr.append(30);

        System.out.println(arr.get(0));
        System.out.println(arr.get(1));
        System.out.println(arr.get(2));
    }
}
