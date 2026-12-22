class Main {
    static int rangeSum(int[] durations, int left, int right) {
        int sum = 0;

        for (int i = left; i <= right; i++) {
            sum += durations[i];
        }

        return sum;
    }

    public static void main(String[] args) {
        int[] durations = {210, 185, 240, 200, 260, 195};

        System.out.println("Query [1, 3] = "
                + rangeSum(durations, 1, 3));

        System.out.println("Query [0, 5] = "
                + rangeSum(durations, 0, 5));
    }
}
