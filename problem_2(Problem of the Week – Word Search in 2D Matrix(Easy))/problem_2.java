class Solution {
    public boolean wordSearch(char[][] matrix, String word) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        
        for (int i = 0; i < rows; i++) {
            StringBuilder rowStr = new StringBuilder();
            for (int j = 0; j < cols; j++) {
                rowStr.append(matrix[i][j]);
            }
            if (rowStr.toString().contains(word)) {
                return true;
            }
        }

        
        for (int j = 0; j < cols; j++) {
            StringBuilder colStr = new StringBuilder();
            for (int i = 0; i < rows; i++) {
                colStr.append(matrix[i][j]);
            }
            if (colStr.toString().contains(word)) {
                return true;
            }
        }

        return false; 
    }

    
    public static void main(String[] args) {
        Solution sol = new Solution();

        char[][] matrix = {
            {'F', 'A', 'C', 'I'},
            {'O', 'B', 'Q', 'P'},
            {'A', 'N', 'O', 'B'},
            {'M', 'A', 'S', 'S'}
        };

        System.out.println(sol.wordSearch(matrix, "FOAM")); 
        System.out.println(sol.wordSearch(matrix, "MASS")); 
        System.out.println(sol.wordSearch(matrix, "FACE")); 
    }
}
