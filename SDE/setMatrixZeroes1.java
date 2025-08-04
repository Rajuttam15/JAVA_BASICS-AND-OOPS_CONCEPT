package SDE;

public class setMatrixZeroes1 {
    public static void main(String [] args) {
        int[][] Matrix = {
            {1, 1, 1},
            {1, 0, 1},
            {1, 1, 1}
        };
        matrix(Matrix);
        for(int i = 0; i < Matrix.length; i++) {
            for(int j = 0; j < Matrix[0].length; j++) {
                System.out.print(Matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void matrix(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;
        // Create a boolean array to track positions of zeros
        boolean[][] zeroPositions = new boolean[m][n];
        for(int i = 0 ; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == 0) {
                    zeroPositions[i][j] = true;
                }
            }
        }

        for(int i = 0 ; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(zeroPositions[i][j]) {
                    mark_row(matrix, i, n);
                    mark_col(matrix, j, m);
                }
            }
        }
        setZeroes(matrix);
    }

    public static void mark_row(int[][] matrix, int i, int n) {
        for(int j = 0; j < n; j++) {
            if(matrix[i][j] != 0) {
                matrix[i][j] = -1;
            }
        }
    }

    public static void mark_col(int[][] matrix, int j, int m) {
        for(int i = 0; i < m; i++) {
            if(matrix[i][j] != 0) {
                matrix[i][j] = -1;
            }
        }
    }

    public static void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                if(matrix[i][j] == -1) {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}
