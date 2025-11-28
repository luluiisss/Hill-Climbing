import java.util.Scanner;

public class Main {

    // Reads multiple inputs and solves each one in order
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int n = sc.nextInt();

            NQueenSolver solver = new NQueenSolver(n);
            int[] solution = solver.solve();

            Board board = new Board(solution);
            board.printMatrix();

            System.out.println();
        }
    }
}
