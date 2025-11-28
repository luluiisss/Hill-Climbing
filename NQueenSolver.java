import java.util.Random;

public class NQueenSolver {

    private final int n;
    private final Random rand;

    public NQueenSolver(int n) {
        this.n = n;
        this.rand = new Random();
    }

    // Computes the number of attacking pairs in a state
    private int heuristic(int[] state) {
        int h = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (state[i] == state[j]) {
                    h++;
                }
                if (Math.abs(state[i] - state[j]) == Math.abs(i - j)) {
                    h++;
                }
            }
        }
        return h;
    }

    // Generates a random initial state
    private int[] randomState() {
        int[] s = new int[n];
        for (int i = 0; i < n; i++) {
            s[i] = rand.nextInt(n);
        }
        return s;
    }

    // Hill-Climbing with random restarts
    public int[] solve() {
        while (true) {

            int[] state = randomState();
            int currentH = heuristic(state);

            if (currentH == 0) {
                return state;
            }

            boolean improved = true;

            while (improved) {
                improved = false;
                int bestH = currentH;
                int bestCol = -1;
                int bestRow = -1;

                for (int col = 0; col < n; col++) {
                    int originalRow = state[col];

                    for (int row = 0; row < n; row++) {
                        if (row == originalRow)
                            continue;

                        state[col] = row;
                        int h = heuristic(state);

                        if (h < bestH) {
                            bestH = h;
                            bestCol = col;
                            bestRow = row;
                            improved = true;
                        }
                    }

                    state[col] = originalRow;
                }

                if (improved) {
                    state[bestCol] = bestRow;
                    currentH = bestH;
                }

                if (currentH == 0) {
                    return state;
                }
            }
        }
    }
}
