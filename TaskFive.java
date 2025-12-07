import java.util.Scanner;
public class TaskFive{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.print("Enter a number: ");
double number = scanner.nextInt();


if(number % 2 == 0){
System.out.print("Even!");
}

else{
System.out.print("Odd!");
}

}

}

