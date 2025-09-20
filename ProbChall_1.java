import java.util.Scanner;

/**
 * ProbChall_1 asks to create a program that has a user enter a number
 * in the range of 1 to 3, and the program displays the roman numeral
 * version of that number
 * 1) create variable int to be used for switch 
 * 2) create Scanner object
 * 3) prompt user to enter integer
 * 4) Use scanner object to assign value entered to int created
 * 5) Use a switch statement to print out the correct result
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/19/25
 */
public class ProbChall_1 { 
    public static void main (String[] args){
        
        int input;
        
        Scanner keyboard = new Scanner(System.in);
        
        System.out.println("Enter an integer from 1 to 3");
        
        input = keyboard.nextInt();
        switch(input){
            case 1:
            //Message to user saying # converted to Roman Numeral is ?
                System.out.println("Your number " + input + ", as a roman numeral is I");
                break;
            ////Repeat for cases 2&3
            case 2:
            //Message to user saying # converted to Roman Numeral is ?
                System.out.println("Your number " + input + ", as a roman numeral is II");
                break;
            case 3:
            //Message to user saying # converted to Roman Numeral is ?
                System.out.println("Your number " + input + ", as a roman numeral is III");
                break;
            
            ////What can you use as a catch all if the user does not enter a number from 1->3
            default:
            
                System.out.println("Your number, " + input + " is invalid." +
                                    " It must be from 1 to 3");            
                break;
        }
    }
}
