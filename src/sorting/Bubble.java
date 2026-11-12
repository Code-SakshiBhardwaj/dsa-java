package sorting;

public class Bubble {
  public static int[] bubbleSort(int[] arr){
    int n = arr.length;
    for(int i = 0; i <= n-1; i++){
      int didSwap = 0;
      for(int j = 0; j <= n-i-2; j++){
        if(arr[j]>arr[j+1]){
          int temp = arr[j];
          arr[j] = arr[j+1];
          arr[j+1] = temp;
          didSwap = 1;
        }
      }
      if(didSwap == 0){
        break;
      }
    }
    return arr;
  }

  public static void printArray(int[] arr){
    for(int num : arr){
      System.out.print(num + " ");
    }
  }

  public static void main(String[] args){
    int[] numbers = {13,46,24,54,20,9};
    printArray(bubbleSort(numbers));
  }

}
