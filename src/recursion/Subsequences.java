package recursion;

import java.util.ArrayList;
import java.util.List;

public class Subsequences {
  public static void printSubsequences(int i, int[] arr, List<Integer> ds){
    if(i == arr.length){
      System.out.println(ds);
      return;
    }
    ds.add(arr[i]);
    printSubsequences(i+1, arr, ds);
    ds.removeLast();
    printSubsequences(i+1, arr, ds);
  }

  public static void main(String[] args){
    int[] arr = {3,1,2};
    List<Integer> ds = new ArrayList<>();
    printSubsequences(0, arr, ds);
  }
}
