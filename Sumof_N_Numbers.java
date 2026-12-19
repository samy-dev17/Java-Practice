import java.util.*;

public class Sumof_N_Numbers {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int sum = 0;
      for(int i=1;i<=a;i++){
        sum+=i;
      }
      System.out.print(sum);
    }
}
