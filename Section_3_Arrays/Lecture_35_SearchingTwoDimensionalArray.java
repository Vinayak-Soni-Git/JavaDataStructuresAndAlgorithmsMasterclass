void main() {
    int[][] arr = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {10, 11, 12}};
    searchingTwoDimensionalArray(10, arr);
}

public void searchingTwoDimensionalArray(int value, int[][] arr) {
    for (int row = 0; row < arr.length; row++) {
        for (int col = 0; col < arr[0].length; col++) {
            if (arr[row][col] == value) {
                System.out.println("value is found at row: " + row + " col: " + col);
                return;
            }
        }
    }
    System.out.println("Value is not found");
}