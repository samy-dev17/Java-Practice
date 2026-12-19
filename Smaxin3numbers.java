import java.util.*;
public class Smaxin3numbers {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int a = sc.nextInt();
      int b = sc.nextInt();
      int c = sc.nextInt();
      int smax =0;
      if(a>b&&a>c){
        if(b>c){
          smax=b;
        }else{
          smax=c;
        }
      }
      else if(b>c){
        if(a>c){
          smax=a;
        }else{
          smax=c;
        }
      }
      else{
        if(a>b){
          smax=a;
        }else{
          smax=b;
        }
      }
      System.out.println(smax);
    }
}
