import java.util.*;
public class Sum_of_Digits {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int sum=0;
      while(a!=0){
       sum = sum + (a%10);
        a/=10;
      }
      System.out.print(sum);
    }
}
