package sorting;

public class Selection {

  public static int[] selectionSort(int[] arr){
    int n = arr.length;
    for(int i = 0; i<=n-2; i++) {
      int minIndex = i;
      for (int j = i; j <= n - 1; j++) {
        if (arr[minIndex] > arr[j]) {
          minIndex = j;
        }
      }
      int temp = arr[i];
      arr[i] = arr[minIndex];
      arr[minIndex] = temp;
    }
    return arr;
  }

  public static void printArray(int[] arr){
    for(int num : arr){
      System.out.print(num + " ");
    }
  }

  public static void main(String[] args) {
    int[] numbers = {13,46,24,52,20,9};
    printArray(selectionSort(numbers));
  }

}
