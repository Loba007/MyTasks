import java.util.Scanner;
public class TaskNine{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.print("Enter color: ");
String color = scanner.nextLine();

if(color.equals("red")){
System.out.println("Stop!");
}

if(color.equals("green")){
System.out.println("Go!");
}

if(color.equals("yellow")){
System.out.println("Wait!");
}


   }
}
