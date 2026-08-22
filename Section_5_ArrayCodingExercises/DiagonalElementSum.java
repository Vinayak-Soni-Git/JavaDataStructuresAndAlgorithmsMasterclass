void main() {
    int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
    System.out.println(diagonalElementSum(arr));
}

static int diagonalElementSum(int[][] arr) {
    int sum = 0;
    int numberOfRows = arr.length;

    for (int i = 0; i < numberOfRows; i++) {
        sum += arr[i][i];
    }
    return sum;
}
