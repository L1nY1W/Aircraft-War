import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StrassenMatrixMultiplicationTest {

    @Test
    void multiply() {
        StrassenMatrixMultiplication smm = new StrassenMatrixMultiplication();
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int[][] expected = {{19, 22}, {43, 50}};
        assertArrayEquals(expected, smm.multiply(A, B));
    }

    @Test
    void sub() {
        StrassenMatrixMultiplication smm = new StrassenMatrixMultiplication();
        int[][] A = {{5, 6}, {7, 8}};
        int[][] B = {{1, 2}, {3, 4}};
        int[][] expected = {{4, 4}, {4, 4}};
        assertArrayEquals(expected, smm.sub(A, B));
    }

    @Test
    void add() {
        StrassenMatrixMultiplication smm = new StrassenMatrixMultiplication();
        int[][] A = {{1, 2}, {3, 4}};
        int[][] B = {{5, 6}, {7, 8}};
        int[][] expected = {{6, 8}, {10, 12}};
        assertArrayEquals(expected, smm.add(A, B));
    }

    @Test
    void split() {
        StrassenMatrixMultiplication smm = new StrassenMatrixMultiplication();
        int[][] P = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}};
        int[][] C = new int[2][2];

        // Test splitting from top-left
        smm.split(P, C, 0, 0);
        assertArrayEquals(new int[][]{{1, 2}, {5, 6}}, C);

        // Test splitting from top-right
        smm.split(P, C, 0, 2);
        assertArrayEquals(new int[][]{{3, 4}, {7, 8}}, C);

        // Test splitting from bottom-left
        smm.split(P, C, 2, 0);
        assertArrayEquals(new int[][]{{9, 10}, {13, 14}}, C);

        // Test splitting from bottom-right
        smm.split(P, C, 2, 2);
        assertArrayEquals(new int[][]{{11, 12}, {15, 16}}, C);
    }

    @Test
    void join() {
        StrassenMatrixMultiplication smm = new StrassenMatrixMultiplication();
        int[][] C = {{1, 2}, {3, 4}};
        int[][] P = new int[4][4];

        // Test joining to top-left
        smm.join(C, P, 0, 0);
        assertArrayEquals(new int[][]{{1, 2, 0, 0}, {3, 4, 0, 0}, {0, 0, 0, 0}, {0, 0, 0, 0}}, P);

        // Test joining to top-right
        smm.join(C, P, 0, 2);
        assertArrayEquals(new int[][]{{1, 2, 1, 2}, {3, 4, 3, 4}, {0, 0, 0, 0}, {0, 0, 0, 0}}, P);

        // Test joining to bottom-left
        smm.join(C, P, 2, 0);
        assertArrayEquals(new int[][]{{1, 2, 1, 2}, {3, 4, 3, 4}, {1, 2, 0, 0}, {3, 4, 0, 0}}, P);

        // Test joining to bottom-right
        smm.join(C, P, 2, 2);
        assertArrayEquals(new int[][]{{1, 2, 1, 2}, {3, 4, 3, 4}, {1, 2, 1, 2}, {3, 4, 3, 4}}, P);
    }
}