package recursion;

import java.util.ArrayList;
import java.util.List;

public class SubsequencesWithSumK {

  public static void printSubsequencesWithSumK(int[] arr, List<Integer> ds, int sum, int k, int i){
    if(i == arr.length){
      if( sum == k ){
        System.out.println(ds);
      }
      return;
    }
    ds.add(arr[i]);
    sum += arr[i];
    printSubsequencesWithSumK(arr, ds, sum, k, i+1);
    sum -= arr[i];
    ds.removeLast();

    printSubsequencesWithSumK(arr, ds, sum, k, i+1);
  }

  public static boolean printAnyOneSubsequenceWithSumK(int[] arr, List<Integer> ds, int sum, int k, int i){
    if(i == arr.length){
      if(sum == k){
        System.out.println(ds);
        return true;
      }
      return false;
    }

    ds.add(arr[i]);
    sum += arr[i];
    if(printAnyOneSubsequenceWithSumK(arr, ds, sum, k, i+1) == true){
      return true;
    }
    ds.removeLast();
    sum -= arr[i];

    if(printAnyOneSubsequenceWithSumK(arr, ds, sum, k, i+1) == true){
      return true;
    }
    return false;
  }

  public static int countSubsequenceWithSumK(int[] arr, int sum, int k, int ind){
    if(ind == arr.length){
      if(sum == k){
        return 1;
      }
      return 0;
    }
    sum += arr[ind];
    int left = countSubsequenceWithSumK(arr, sum, k, ind+1);

    sum-= arr[ind];
    int right = countSubsequenceWithSumK(arr, sum, k, ind+1);

    return left + right;
  }

  public static void main(String[] args){
    int[] arr = {1,2,1};
    List<Integer> ds = new ArrayList<>();
    printSubsequencesWithSumK(arr, ds, 0, 2, 0);
    printAnyOneSubsequenceWithSumK(arr, ds, 0, 2, 0);
    System.out.println(countSubsequenceWithSumK(arr, 0, 2, 0));
  }
}
