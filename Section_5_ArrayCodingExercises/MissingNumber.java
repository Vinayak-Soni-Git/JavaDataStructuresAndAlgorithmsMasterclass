void main() {

}

static int findMissingNumber(int[] arr) {
    int n = arr.length + 1;
    int expectedSum = n * (n + 1) / 2;
    int actualSum = 0;

    for (int number : arr) {
        actualSum += number;
    }
    return expectedSum - actualSum;
}