package SDE;
//most optimized approach to set matrix zeroes
public class setMatrixZeroes2 {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 1, 1, 1},
            {1, 0, 1, 1},
            {1, 1, 1, 0},
            {1, 1, 1, 1}
        };
        setZeroes(matrix);
        for(int i = 0; i < matrix.length; i++) {
            for(int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void setZeroes(int[][] matrix) {
        int col0 = 1;
        int m = matrix[0].length;// no. of columns
        int n = matrix.length;// no. of rows
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m ; j++) {
                if(matrix[i][j] == 0) {
                    matrix[i][0] = 0;
                    if(j != 0) {
                        matrix[0][j] = 0;
                    }
                    else {
                        col0 = 0;
                    }
                }
            }
        }
        // Now, we will set the elements to zero except for the first row and first column
        for( int i = 1; i < n ; i++) {
            for(int j = 0; j < m; j++) {
                if(matrix[i][j] != 0) { // check if the element is not zero
                    if(matrix[i][0]== 0 || matrix[0][j] == 0) { // check if the first row or first column is marked
                        matrix[i][j] =0;
                    }
                }
            }
        }
        // Finally, we will set the first row  to zero if needed
        if(matrix[0][0] == 0) {
            for(int j = 0; j < m; j++) {
                matrix[0][j] = 0;
            }

        }
        // If col0 is 0, we will set the first column to zero
        if(col0 == 0) {
            for(int i = 0; i < n; i++) {
                matrix[i][0] = 0;
            }
        }
    }
}


//time complexity: O(m*n)
//space complexity: O(1) (in place modification of the matrix)
// This approach uses the first row and first column of the matrix to mark which rows and columns should be set to zero.
// The first row and first column are used as markers, and a separate variable is used to track if the first column should be set to zero.
// This avoids the need for an additional boolean matrix, thus optimizing space usage.
