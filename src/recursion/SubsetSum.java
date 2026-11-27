package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SubsetSum {
  public static List<Integer> subsetSumI(int[] arr){
    List<Integer> ds = new ArrayList<>();
    getSubsetSumI(arr,0,0,ds);
    Collections.sort(ds);
    return ds;
  }

  private static void getSubsetSumI(int[] arr, int sum, int ind, List<Integer> ds){
    if(ind == arr.length){
      ds.add(sum);
      return;
    }
    getSubsetSumI(arr, sum+arr[ind],ind+1,ds);
    getSubsetSumI(arr,sum,ind+1,ds);
  }

  public static List<List<Integer>> subsetSumII(int[] nums){
    Arrays.sort(nums);
    List<List<Integer>> ans = new ArrayList<>();
    getSubsetSumII(0, nums, new ArrayList<>(),ans);
    return ans;
  }

  private static void getSubsetSumII(int ind, int[] arr, List<Integer> ds, List<List<Integer>> ans){
    ans.add(new ArrayList<>(ds));
    for(int i = ind; i<arr.length; i++){
      if(i != ind && arr[i] == arr[i-1]) continue;
      ds.add(arr[i]);
      getSubsetSumII(ind+1, arr, ds, ans);
      ds.removeLast();
    }
  }

  public static void main(String[] args){
    int[] arrI = {1,2,3,4};
    int[] arrII = {1,2,2,3};
    System.out.println(subsetSumI(arrI));
    System.out.println(subsetSumII(arrII));
  }
}
