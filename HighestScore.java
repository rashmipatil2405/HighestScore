class HighestScore {
    public static int maxScore(int a, int b, int c) {
        // Finds the maximum of three numbers
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        // Prints the highest score among the three
        System.out.println("Highest score: " + maxScore(75, 88, 68));
    }
}