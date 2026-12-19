import java.util.*;
public class Grade{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int a = sc.nextInt();
    if(a<0||a>100){
      System.out.print("Invalid input");
    }
    else if(a>=90 && a<=100){
      System.out.println("A");
    }else if (a>=70 && a<90){
    System.out.println("B");
      }
    else{
        System.out.println("C");
      }  
  }
}
