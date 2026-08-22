void main() {

}

static void searchElement(int[] arr, int value) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == value) {
            System.out.println("Value is found at the index " + i);
            return;
        }
    }
    System.out.println(value + " is not found");
}