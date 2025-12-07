import java.util.Scanner;
public class TaskSeven{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.print("Enter password: ");
String password = scanner.nextLine();

  if (password.equals("secret123")){
    System.out.print("Access granted! Welcome!");
  }
  else{
    System.out.print("Access Denied!");
  }


  }

}
