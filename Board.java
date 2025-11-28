public class Board {
    private final int[] state;
    private final int n;

    // Constructor storing the final queen placement
    public Board(int[] solution) {
        this.state = solution;
        this.n = solution.length;
    }

    // Builds the 0/1 matrix representation
    public int[][] buildMatrix() {
        int[][] mat = new int[n][n];
        for (int col = 0; col < n; col++) {
            mat[state[col]][col] = 1;
        }
        return mat;
    }

    // Prints the matrix in the required format
    public void printMatrix() {
        int[][] mat = buildMatrix();
        for (int i = 0; i < n; i++) {
            System.out.print("{ ");
            for (int j = 0; j < n; j++) {
                System.out.print(mat[i][j]);
                if (j < n - 1)
                    System.out.print(", ");
            }
            System.out.println(" }");
        }
    }
}
