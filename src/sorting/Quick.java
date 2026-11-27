package sorting;

public class Quick {
  public static void quickSort(int[] arr, int low, int high){
   if(low < high){
     int partitionIndex = partitionIndex(arr, low, high);
     quickSort(arr, low, partitionIndex-1);
     quickSort(arr, partitionIndex+1, high);
   }
  }

  public static int partitionIndex(int[] arr, int low, int high){
    int pivot = low;
    int i = low;
    int j = high;
    while(i < j){
      while(arr[pivot] >= arr[i] && i <= high-1){
        i++;
      }
      while(arr[pivot] < arr[j] && j >= low+1){
        j--;
      }
      if(i < j){
        swap(arr, i,j);
      }
    }
    swap(arr, pivot, j);
    return j;
  }

  public static void swap(int[] arr, int i, int j){
    int temp = arr[i];
    arr[i] = arr [j];
    arr[j] = temp;
  }

  public static void printArray(int[] arr){
    for(int num : arr){
      System.out.print(num + " ");
    }
  }

  public static void main(String[] args){
    int[] arr = {5,4,3,2,1};
    quickSort(arr, 0, arr.length-1);
    printArray(arr);
  }
}
