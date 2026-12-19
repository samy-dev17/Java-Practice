import java.util.*;

public class Product_of_Digits {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      if(a==0){
        System.out.print(0);
      }else{
      int pro=1;
      while(a!=0){
       pro = pro * (a%10);
        a/=10;
      }
      System.out.print(pro);
    }
}}
