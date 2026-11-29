// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Scanner input2 = new Scanner(System.in);
        //System.out.print("Enter your number: ");
        //int num = input.nextInt();

        int option;

        do {
          System.out.println("Select one option");
          System.out.println("1. Addition");
          System.out.println("2. Subtraction");
          System.out.println("3. Division");
          System.out.println("4. Multiplication");
          System.out.println("5. Exit");
          System.out.print("Your option:");
          option = input.nextInt();
        } while (option != 5);
        
        

        System.out.println("This is the end");
        // input.close();
    }
}