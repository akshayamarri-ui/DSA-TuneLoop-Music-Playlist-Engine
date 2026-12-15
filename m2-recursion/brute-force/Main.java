class Main {
    public static void main(String[] args) {

        int n = 7;
        int k = 3;

        boolean[] eliminated = new boolean[n];

        int remaining = n;
        int index = 0;

        while (remaining > 1) {

            int count = 0;

            while (count < k) {

                if (!eliminated[index]) {
                    count++;
                }

                if (count == k) {
                    eliminated[index] = true;
                    remaining--;
                    System.out.println("Eliminated person: " + (index + 1));
                    break;
                }

                index = (index + 1) % n;
            }

            index = (index + 1) % n;
        }

        for (int i = 0; i < n; i++) {
            if (!eliminated[i]) {
                System.out.println("Survivor: " + (i + 1));
                break;
            }
        }
    }
}
