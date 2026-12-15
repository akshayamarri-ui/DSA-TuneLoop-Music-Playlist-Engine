class Main {
    public static void main(String[] args) {
        int[] history = {4, 2, 4, 7, 9, 2, 4, 7};

        int mostPlayed = -1;
        int maxCount = 0;
        int distinct = 0;

        for (int i = 0; i < history.length; i++) {
            int count = 0;

            for (int j = 0; j < history.length; j++) {
                if (history[i] == history[j]) {
                    count++;
                }
            }

            boolean alreadyCounted = false;

            for (int j = 0; j < i; j++) {
                if (history[i] == history[j]) {
                    alreadyCounted = true;
                    break;
                }
            }

            if (!alreadyCounted) {
                distinct++;

                if (count > maxCount) {
                    maxCount = count;
                    mostPlayed = history[i];
                }
            }
        }

        System.out.println("Most frequent song = " + mostPlayed);
        System.out.println("Count = " + maxCount);
        System.out.println("Distinct songs = " + distinct);
    }
}
