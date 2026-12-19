import java.util.*;

public class Countdigit {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int count=0;
      if(a==0){
        count++;
      }
      while(a!=0){
       int b = a%10;
        count++;
        a/=10;
      }
      System.out.print(count);
    }
}
