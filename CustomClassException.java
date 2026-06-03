import java.util.*;

class InvalidAgeException extends Exception{
public InvalidAgeException(String message){
    super(message);
}
}
public class CustomClassException{
public static void main(String[] args){
    System.out.println("Enter your age");
    Scanner s = new Scanner(System.in);
    try{
    int n = s.nextInt();
    if(n<18){
        throw new InvalidAgeException("Age must be greater than 18");
    }

   }
   catch(InvalidAgeException e){
    System.out.print(e.getMessage());
   }
}
}