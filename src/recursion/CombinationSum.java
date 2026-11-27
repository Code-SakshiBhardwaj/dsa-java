package recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {

  public static List<List<Integer>> combinationSumI(int[] candidates, int target){
    List<List<Integer>> ans = new ArrayList<>();
    findcombinationsI(candidates, 0, target, new ArrayList<>(), ans);
    return ans;
  }

  private static void findcombinationsI(int[] arr, int ind, int target, List<Integer> ds, List<List<Integer>> ans){

    if(target == 0){
      ans.add(new ArrayList<>(ds));
      return;
    }

    if(ind == arr.length || target < 0){
      return;
    }

    if(arr[ind] <= target){
      ds.add(arr[ind]);
      findcombinationsI(arr, ind, target-arr[ind], ds, ans);
      ds.removeLast();
    }
    findcombinationsI(arr, ind+1, target, ds, ans);
  }

  public static List<List<Integer>> combinationSumII(int[] candidates, int target){
    List<List<Integer>> ans = new ArrayList<>();
    Arrays.sort(candidates);
    findCombinationsII(candidates, 0, target, new ArrayList<>(),ans);
    return ans;
  }

  private static void findCombinationsII(int[] arr, int ind, int target, List<Integer> ds, List<List<Integer>> ans){
    if(target == 0){
      ans.add(new ArrayList<>(ds));
      return;
    }

    for(int i = ind; i < arr.length; i++){
      if(i > ind && arr[i] == arr[i-1]) continue;
      if(arr[i] > target) break;

      ds.add(arr[i]);
      findCombinationsII(arr, i+1, target-arr[i],ds, ans);
      ds.removeLast();
    }
  }
  public static void main(String[] args){
    int[] arrI = {2,3,6,7};
    System.out.println(combinationSumI(arrI, 7));
    int[] arrII = {1,1,1,2,2};
    System.out.println(combinationSumII(arrII,4));
  }
}
