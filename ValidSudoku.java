

import java.util.HashSet;
import java.util.Set;

public class ValidSudoku {
    public static boolean isValidSudoku(char[][] board) {
        Set<String>[] rows = new HashSet[9];
        Set<String>[] cols = new HashSet[9];
        Set<String>[] boxes = new HashSet[9];
        
        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }
        
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char cell = board[i][j];
                if (cell != '.') {
                    String key = Character.toString(cell);
                    String rowKey = "r" + i + key;
                    String colKey = "c" + j + key;
                    String boxKey = "b" + (i / 3) * 3 + (j / 3) + key;
                    
                    if (rows[i].contains(rowKey) || 
                        cols[j].contains(colKey) || 
                        boxes[(i / 3) * 3 + j / 3].contains(boxKey)) {
                        return false;
                    }
                    
                    rows[i].add(rowKey);
                    cols[j].add(colKey);
                    boxes[(i / 3) * 3 + j / 3].add(boxKey);
                }
            }
        }
        return true;
    }
    
    public static void printBoard(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        // Example 1: Valid board
        char[][] board1 = {
            {'5','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        System.out.println("Example 1:");
        printBoard(board1);
        System.out.println("Valid: " + isValidSudoku(board1));  // true
        
        // Example 2: Invalid (duplicate 8 in top-left box)
        char[][] board2 = {
            {'8','3','.','.','7','.','.','.','.'},
            {'6','.','.','1','9','5','.','.','.'},
            {'.','9','8','.','.','.','.','6','.'},
            {'8','.','.','.','6','.','.','.','3'},
            {'4','.','.','8','.','3','.','.','1'},
            {'7','.','.','.','2','.','.','.','6'},
            {'.','6','.','.','.','.','2','8','.'},
            {'.','.','.','4','1','9','.','.','5'},
            {'.','.','.','.','8','.','.','7','9'}
        };
        System.out.println("Example 2:");
        printBoard(board2);
        System.out.println("Valid: " + isValidSudoku(board2));  // false
    }
}
