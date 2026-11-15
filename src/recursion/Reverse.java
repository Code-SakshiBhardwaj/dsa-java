package recursion;

public class Reverse {

  public static int[] reverse(int i, int j, int[] arr){
    if(i >= j){
      return arr;
    }

    int temp = arr[i];
    arr[i] = arr[j];
    arr[j] = temp;

    return reverse(i+1, j-1, arr);
  }

  public static int[] reverse(int i, int[] arr){
    int n = arr.length;
    if( i >= n/2){
      return arr;
    }
    int temp = arr[i];
    arr[i] = arr[n-i-1];
    arr[n-i-1] = temp;
    return reverse(i+1, arr);
  }

  public static boolean isPalindrome(int i, String s){
    int n = s.length();
    if( i >= n-i-1){
      return true;
    }
    if(s.charAt(i) != s.charAt(n-i-1)){
      return false;
    }
    return isPalindrome(i+1,s);
  }

  public static int fibonacci(int n){
    if (n <= 1){
      return n;
    }
    return fibonacci(n-1) + fibonacci(n-2);
  }

  public static void printArray(int[] arr){
    for(int num : arr){
      System.out.print(num + " ");
    }
    System.out.print("\n");
  }

  public static void main(String[] args){
    int[] arr = {5,4,3,2,1};
    printArray(reverse(0,arr.length-1,arr));
    printArray(reverse(0, arr));
    System.out.println(isPalindrome(0,"madam"));
    System.out.print(fibonacci(5));
  }
}

