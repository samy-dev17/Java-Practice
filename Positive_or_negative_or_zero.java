import java.util.*;
public class Positive_or_negative_or_zero{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int a = sc.nextInt();
    if(a<0){
      System.out.println("Negative");
    }else if (a==0){
    System.out.println("Zero");
      }
      else{
        System.out.println("Positive");
      }  
      }
}
