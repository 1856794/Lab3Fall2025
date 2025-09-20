import java.util.Scanner;

/**
 * Program takes in 3 non negative integers using scanner and displays
 * them in increasing order
 * 1) create 6 variables for the inputs, and the sort
 * 2) create a scanner object and take 3 input numbers
 * 3) check if n1 is smallest, then check if n2 or n3 is smaller/larger
 * 3) check if n2 is smallest, then check if n1 or n3 is smaller/larger
 * 4) neither n1 or n2 is smallest, so n3 must be the smallest. Check
 * which is smaller/larger between n1 and n2
 * 5) display results
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/19/2025
 */

public class Sorting //Remove _Starter.
{
    public static void main (String[] args){
        //int vars for each number (ie n1) and ints for low, med, high
        int n1, n2, n3, low, mid, high;
        
        //Create a Scanner object
        Scanner keyboard = new Scanner(System.in);
        //prompt and use Scanner object collect 3 numbers to be sorted
        System.out.println("Enter your 3 numbers in any order");
        n1 = keyboard.nextInt();
        n2 = keyboard.nextInt();
        n3 = keyboard.nextInt();

        ////Look for when n1 is smallest section
        if ((n1 <= n2) && (n1 <= n3)){ 
            //set n1 to low
            low = n1;
            //figure out if n2 is smaller or equal to n3, 
                
                if (n2 < n3){
                    mid = n2;
                    high = n3;
                }
                else {
                    high = n2;
                    mid = n3;
                }
                
        }
        
        ////n1 isnt smallest if this runs, so if n1 < n3, its low
        else if (n2 <= n3) { //n2 is smallest
            //set n2 to low
            low = n2;
            //figure out if n1 is smaller or equal to n3, 
                if(n1 <= n3){
                    mid  = n1;
                    high = n3;
                }
                else{
                    
                    mid = n3;
                    high = n1;
                }
                
        }
        
        ////If this runs, n3 has to be the smallest
        else { ////n3 is smallest
            //set n3 to low
            low = n3;
            //figure out if n1 is smaller or equal to n2,
                if (n1 <= n2){
                    mid = n1;
                    high = n2;
                }
                else{
                    mid = n2;
                    high = n1;
                }
        }
        //result printout
        System.out.println("The results from smallest to largest are: " +
                            low + " " + mid + " " + high);
    }////end main
}////end class
