void main() {
    int[] arr = {45, 50, 22, 1, 10, 100, 110};
    System.out.println(Arrays.toString(bestAndSecondBestScore(arr)));
}

static int[] bestAndSecondBestScore(int[] arr) {
    int firstHighest = Integer.MIN_VALUE;
    int secondHighest = Integer.MIN_VALUE;

    for (int score : arr) {
        if (score > firstHighest) {
            secondHighest = firstHighest;
            firstHighest = score;
        } else if (score > secondHighest && score < firstHighest) {
            secondHighest = score;
        }
    }

    return new int[]{firstHighest, secondHighest};
}
