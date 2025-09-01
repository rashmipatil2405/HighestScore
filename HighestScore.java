class HighestScore {
    public static int maxScore(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }

    public static void main(String[] args) {
        System.out.println("Highest score: " + maxScore(75, 88, 68));
    }
}