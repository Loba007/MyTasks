import java.util.Scanner;
public class TaskThree{
   public static void main(String[] args){
Scanner scanner = new Scanner(System.in);
System.out.print("Guess a number: ");
int favoriteNumber = 7;
int number = scanner.nextInt();

if(number == favoriteNumber){
System.out.println("That's my favorite number!");
}
else{
System.out.println("Nice try, guess again!");
}


}



}
