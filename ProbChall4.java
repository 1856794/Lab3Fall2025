import java.util.Scanner;

/**
 * ProbChall_4 asks the user to input three exam scores, and returns
 * the average grade to one deicmal place, along with the letter grade
 * 1) create 3 int variables for each exam score, and a double for average
 * 2) create a scanner object and get user input for each grade
 * 3) calculate average using casting
 * 4) use multibranch if-else statement to print the correct grade
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/19/2025
 */
public class ProbChall4 
{
    public static void main (String[] args){
        //int vars for 3 exams 
        int exam1, exam2, exam3;
        //double var for avg
        double average;
        //char var for grade  
        char grade;
        //get user input for each exam via Scanner. 
        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter your first exam score:");
        exam1 = keyboard.nextInt();
        
        System.out.println("Enter your second exam score:");
        exam2 = keyboard.nextInt();
        
        System.out.println("Enter your third exam score:");
        exam3 = keyboard.nextInt();
        
        //calculate average
        average = (double)(exam1 + exam2 + exam3)/3;
        //Create Multibrach if-else statement for grades
        if(average < 60){
            grade = 'F';
        }
        else if(average < 70){
            grade = 'D';
        }
        else if(average < 80){
            grade = 'C';
        }
        else if (average < 90){
            grade = 'B';
        }
        else{
            grade = 'A';
        }
        ////console output
        //Use printf along with %c and %.1f placeholders so that average is 1 decimal place and letter grade is on next line    
        System.out.printf("With an average of %.1f,\n" +
                          "Your grade is %c.", average, grade);
        
                           
    }////end main
}////end class
