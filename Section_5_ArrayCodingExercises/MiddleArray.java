void main() {
    int[] arr = {1, 2, 3, 4, 5, 6};
    System.out.println(Arrays.toString(middleArray(arr)));
}

static int[] middleArray(int[] arr) {
    if (arr.length < 2) {
        return new int[0];
    }

    int[] middleArray = new int[arr.length - 2];
    int index = 1;
    while (index < arr.length - 1) {
        middleArray[index - 1] = arr[index];
        index++;
    }
    return middleArray;
}