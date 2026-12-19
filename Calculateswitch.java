import java.util.*;
public class Calculateswitch{
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int b = sc.nextInt();
      sc.nextLine();
      String c = sc.nextLine();
      switch(c){
        case "+":
         System.out.print(a+b);
         break;
        case "-":
         System.out.print(a-b);
         break;
        case "*":
         System.out.print(a*b);
         break;
        case "/":
         System.out.print(a/(double)b);
         break;
        default:
         System.out.print("Invalid");
      }
    }
}
