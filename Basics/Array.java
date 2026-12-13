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
    }
}
