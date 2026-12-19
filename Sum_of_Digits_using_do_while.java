import java.util.*;

public class Sum_of_Digits_using_do_while {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int sum=0;
      do{
        sum+=(a%10);
       a/=10;
      }while(a!=0);
      System.out.println(sum);
}}
