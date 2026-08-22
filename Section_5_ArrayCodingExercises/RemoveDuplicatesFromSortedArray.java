void main() {

}

static int removeDuplicatesFromSortedArray(int[] arr){
    if (arr.length == 0) return 0;

    int i= 0 ;
    for(int j = 1;i<arr.length;i++){
        if(arr[j] != arr[i]){
            i++;
            arr[i] = arr[j];
        }
    }
    return i+1;
}
