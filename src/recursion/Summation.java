package recursion;

public class Summation {

  //parameterized
  public static void summation(int n, int sum){
    if(n == 0){
      System.out.println(sum);
      return;
    }
    summation(n-1, sum+n);
  }

  //Functional
  public static int summation(int n){
    if(n == 0){
      return 0;
    }
    return n + summation(n-1);
  }

  public static void main(String[] args){
    summation(5,0);
    System.out.print(summation(5));
  }
}
