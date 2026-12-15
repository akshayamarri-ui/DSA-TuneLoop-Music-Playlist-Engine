class Main {
    public static void main(String[] args) {

        int[] history = {4, 2, 4, 7, 9, 2, 4, 7};

        int maxId = -1;

        for (int song : history) {
            if (song > maxId) {
                maxId = song;
            }
        }

        int[] count = new int[maxId + 1];

        for (int song : history) {
            count[song]++;
        }

        int mostPlayed = -1;
        int maxCount = 0;
        int distinct = 0;

        for (int i = 0; i < count.length; i++) {

            if (count[i] > 0) {
                distinct++;
            }

            if (count[i] > maxCount) {
                maxCount = count[i];
                mostPlayed = i;
            }
        }

        System.out.println("Most frequent song = " + mostPlayed);
        System.out.println("Count = " + maxCount);
        System.out.println("Distinct songs = " + distinct);
    }
}
