class Main {

    static long bruteForce(int[] history) {
        long operations = 0;
        int mostPlayed = -1;
        int maxCount = 0;
        int distinct = 0;

        for (int i = 0; i < history.length; i++) {
            int count = 0;

            for (int j = 0; j < history.length; j++) {
                operations++;
                if (history[i] == history[j]) {
                    count++;
                }
            }

            boolean seen = false;

            for (int j = 0; j < i; j++) {
                operations++;
                if (history[i] == history[j]) {
                    seen = true;
                    break;
                }
            }

            if (!seen) {
                distinct++;

                if (count > maxCount) {
                    maxCount = count;
                    mostPlayed = history[i];
                }
            }
        }

        return operations;
    }

    static long efficient(int[] history) {
        int[] count = new int[100];
        long operations = 0;

        for (int song : history) {
            count[song]++;
            operations++;
        }

        int mostPlayed = -1;
        int maxCount = 0;
        int distinct = 0;

        for (int i = 0; i < count.length; i++) {
            operations++;

            if (count[i] > 0) {
                distinct++;
            }

            if (count[i] > maxCount) {
                maxCount = count[i];
                mostPlayed = i;
            }
        }

        return operations;
    }

    public static void main(String[] args) {

        int[] sizes = {100, 500, 1000, 5000};

        System.out.println("M1 PERFORMANCE COMPARISON");
        System.out.println("----------------------------------------");
        System.out.printf("%-12s %-20s %-20s%n",
                "Input Size", "Brute Force Ops", "Efficient Ops");

        for (int n : sizes) {

            int[] history = new int[n];

            for (int i = 0; i < n; i++) {
                history[i] = (i * 17 + 3) % 100;
            }

            long bruteOps = bruteForce(history);
            long efficientOps = efficient(history);

            System.out.printf("%-12d %-20d %-20d%n",
                    n, bruteOps, efficientOps);
        }
    }
}
