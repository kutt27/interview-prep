class Array {
    static void traverseArray(int[] scores) {
        if (scores.length == 0) {
            throw new ArrayIndexOutOfBoundsException();
        } 
        System.out.println("The scores are");
        for (int i = 0; i < scores.length; i++) {
            System.out.println(scores[i]);
        }
    }

    static void traverseArrayRead(int[] scores) {
        if (scores.length == 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        System.out.println("Read only traversal");
        for (int num: scores) {
            System.out.println(num);
        }
    }
    
    static void twoDimTraversal(int[][] grid) {
        // outer: rows, inner: columns
        System.out.println("Normal traversal using two for loops");
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid.length; c++) {
                System.out.println(grid[r][c] + " ");
            }
            System.out.println();
        }
    }
    
    static void twoDimTraversalEnhanced(int[][] grid) {
        System.out.println("Enhanced 2D variation of traversal");
        for (int[] row: grid) {
            for (int val: row) {
                System.out.println(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        // simple array
        int[] score = new int[5];
        int[] scores = {10, 20, 30, 40, 50};
        // useful when declaration is later
        int[] scores_later; 
        scores = new int[] {10, 20, 30, 40, 50};

        // question: why can't we use int scores[]? -> It's acceptable and C-style. But java convention is int[] scores.
        
        // Traversal
        traverseArray(scores);
        // read only traversal
        traverseArrayRead(scores);

        // 2D Arrays
        // int[][] grid = new int[3][4];
        // initialize values
        int[][] grid = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        twoDimTraversal(grid);
        twoDimTraversalEnhanced(grid);
    }
}
