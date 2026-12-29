
public class Matrix {

    private int[][] matrix;
    private int rows;
    private int columns;

    // 1. Initialization
    public Matrix(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;

        matrix = new int[rows][columns];
    }

    // 2. Insert / Update element
    public void set(int row, int column, int value) {
        matrix[row][column] = value;
    }

    // 3. Get element
    public int get(int row, int column) {
        return matrix[row][column];
    }

    // 4. Display matrix
    public void display() {
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < columns; j++) {
                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }
    }

    // 5. Transpose matrix
    public void transpose() {

        int[][] result = new int[columns][rows];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[j][i] = matrix[i][j];
            }
        }

        matrix = result;

        int temp = rows;
        rows = columns;
        columns = temp;
    }

    // Testing
    public static void main(String[] args) {

        Matrix m = new Matrix(2, 3);

        m.set(0, 0, 1);
        m.set(0, 1, 2);
        m.set(0, 2, 3);

        m.set(1, 0, 4);
        m.set(1, 1, 5);
        m.set(1, 2, 6);

        System.out.println("Original Matrix:");
        m.display();

        System.out.println("Element at [1][2]: " + m.get(1, 2));

        m.transpose();

        System.out.println("Transpose Matrix:");
        m.display();
    }
}
