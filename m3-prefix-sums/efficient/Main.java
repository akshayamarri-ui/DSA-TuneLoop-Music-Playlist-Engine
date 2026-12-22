class Main {
    public static void main(String[] args) {
        int[] durations = {210, 185, 240, 200, 260, 195};

        int[] prefix = new int[durations.length];

        prefix[0] = durations[0];

        for (int i = 1; i < durations.length; i++) {
            prefix[i] = prefix[i - 1] + durations[i];
        }

        int left = 1;
        int right = 3;

        int sum;

        if (left == 0) {
            sum = prefix[right];
        } else {
            sum = prefix[right] - prefix[left - 1];
        }

        System.out.println("Query [1, 3] = " + sum);

        left = 0;
        right = 5;

        if (left == 0) {
            sum = prefix[right];
        } else {
            sum = prefix[right] - prefix[left - 1];
        }

        System.out.println("Query [0, 5] = " + sum);
    }
}
