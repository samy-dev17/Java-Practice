import java.util.*;
public class Calculate{
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
   int b= sc.nextInt();
     System.out.println("Addition : "+(a+b));
      System.out.println("Subraction : "+(a-b));
      System.out.println("Multiply : "+a*b);
      System.out.println("Divide : "+a/(double)b);
      System.out.println("Remainder : "+a%b);
    }
}
