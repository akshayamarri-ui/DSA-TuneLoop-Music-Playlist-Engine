class Main {

    static long recursiveCalls;

    static int josephus(int n, int k) {
        recursiveCalls++;

        if (n == 1) {
            return 0;
        }

        return (josephus(n - 1, k) + k) % n;
    }

    static long bruteOperations;

    static int bruteForce(int n, int k) {
        boolean[] eliminated = new boolean[n];

        int remaining = n;
        int index = 0;

        while (remaining > 1) {
            int count = 0;

            while (count < k) {
                bruteOperations++;

                if (!eliminated[index]) {
                    count++;
                }

                if (count == k) {
                    eliminated[index] = true;
                    remaining--;
                    break;
                }

                index = (index + 1) % n;
            }

            index = (index + 1) % n;
        }

        for (int i = 0; i < n; i++) {
            if (!eliminated[i]) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] sizes = {100, 500, 1000, 2000};
        int k = 3;

        System.out.println("M2 PERFORMANCE COMPARISON");
        System.out.println("---------------------------------------------");
        System.out.printf("%-12s %-22s %-22s%n",
                "Input Size", "Brute Force Steps", "Recursive Calls");

        for (int n : sizes) {

            bruteOperations = 0;
            recursiveCalls = 0;

            int bruteResult = bruteForce(n, k);
            int recursiveResult = josephus(n, k);

            System.out.printf("%-12d %-22d %-22d%n",
                    n, bruteOperations, recursiveCalls);

            if (bruteResult != recursiveResult) {
                System.out.println("ERROR: Results do not match!");
            }
        }
    }
}
