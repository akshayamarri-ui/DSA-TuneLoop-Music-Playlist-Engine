class Main {
    static long bruteOps;
    static long prefixOps;

    static int bruteForce(int[] arr, int left, int right) {
        int sum = 0;

        for (int i = left; i <= right; i++) {
            bruteOps++;
            sum += arr[i];
        }

        return sum;
    }

    static int prefixSum(int[] arr, int left, int right) {
        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];
        prefixOps++;

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
            prefixOps++;
        }

        prefixOps++;

        if (left == 0) {
            return prefix[right];
        }

        return prefix[right] - prefix[left - 1];
    }

    public static void main(String[] args) {
        int[] sizes = {100, 500, 1000, 2000};

        System.out.println("M3 PERFORMANCE COMPARISON");
        System.out.println("------------------------------------------------");
        System.out.printf("%-13s %-22s %-20s%n",
                "Input Size", "Brute Force Ops", "Prefix Sum Ops");

        for (int n : sizes) {
            int[] arr = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = (i % 100) + 1;
            }

            bruteOps = 0;
            prefixOps = 0;

            int left = n / 4;
            int right = (3 * n / 4) - 1;

            bruteForce(arr, left, right);
            prefixSum(arr, left, right);

            System.out.printf("%-13d %-22d %-20d%n",
                    n, bruteOps, prefixOps);
        }
    }
}
