import java.util.*;
public class Variable  {
  public static void main(String[] args) {
  Scanner sc = new Scanner(System.in);
  String name = sc.nextLine();
  int age = sc.nextInt();
  int mark= sc.nextInt();
  sc.nextLine();
  String grade = sc.nextLine();
  String result = "Fail";
  if(mark>=60){
result = "Passed";
    }
System.out.println("Name : "+name);
System.out.println("Age : "+age);
System.out.println("Mark : "+mark);
System.out.println("Grade : "+grade);
System.out.println(result);
}
}
