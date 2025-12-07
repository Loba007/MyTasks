import java.util.Scanner;
public class TaskFiftheen{
public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.print("Guess an animal: ");
String myAnimal = scanner.nextLine();

if(myAnimal.equals("dog")){
System.out.println("Correct! It's a dog!");
}

else{
System.out.println("Nope, it's a dog!'");
}

  }
}
