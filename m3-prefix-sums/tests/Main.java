class Main {
    static int rangeSum(int[] arr, int left, int right) {
        int[] prefix = new int[arr.length];

        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        if (left == 0) {
            return prefix[right];
        }

        return prefix[right] - prefix[left - 1];
    }

    static void test(int[] arr, int left, int right, int expected) {
        int actual = rangeSum(arr, left, right);

        System.out.println("Query [" + left + ", " + right + "]");
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + actual);

        if (actual == expected) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }

        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        int[] a = {210, 185, 240, 200, 260, 195};
        int[] b = {10, 20, 30};

        test(a, 1, 3, 625);
        test(a, 0, 5, 1290);
        test(a, 2, 2, 240);
        test(b, 0, 0, 10);
        test(b, 1, 2, 50);
    }
}
