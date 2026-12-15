class Main {
    static void test(int[] history) {
        int distinct = 0;
        int mostPlayed = -1;
        int maxCount = 0;

        for (int i = 0; i < history.length; i++) {
            int count = 0;

            for (int j = 0; j < history.length; j++) {
                if (history[i] == history[j]) {
                    count++;
                }
            }

            boolean seen = false;
            for (int j = 0; j < i; j++) {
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

        System.out.println("Most played: " + mostPlayed);
        System.out.println("Count: " + maxCount);
        System.out.println("Distinct: " + distinct);
        System.out.println("-------------------");
    }

    public static void main(String[] args) {
        System.out.println("Test 1: Normal history");
        test(new int[]{4, 2, 4, 7, 9, 2, 4, 7});

        System.out.println("Test 2: All songs unique");
        test(new int[]{1, 2, 3, 4});

        System.out.println("Test 3: All songs repeated");
        test(new int[]{5, 5, 5, 5});

        System.out.println("Test 4: Empty history");
        test(new int[]{});
    }
}
