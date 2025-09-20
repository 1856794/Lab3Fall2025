import java.util.Scanner;

/**
 * Code takes as input a date in mm/dd/yyyy format and returns whether
 * or not the date is valid. Checks for correct number of days, 31 vs 30,
 * and leap years and february.
 * 1) Create all necessary variables of ints and strings
 * 2) create scanner object and take input of mm/dd/yyyy
 * 3) create flag variable and set to false
 * 4) make sure days is not < 0 or > 31, and make sure 30 day months
 * dont have 31 days
 * 5) February, check if leap year, then check valid dates, 
 * then check if not leap year and check valid dates.
 * 6) create default output if months are not between 1 and 12
 * 7) then print result based on whether or not flag, isValid, is true
 * 
 * @author Robert Padilla
 * @version v1.0
 * @since 9/20/2025
 */

public class ValidDate { //Remove _Starter.
    public static void main (String[] args){
        int month, day, year;
        String temp, output;
        Scanner keyboard = new Scanner(System.in);
        keyboard.useDelimiter("/");

        output = "";
        System.out.println("Please enter a date in mm/dd/yyy format");
        month = keyboard.nextInt();
        day = keyboard.nextInt();
        temp = keyboard.nextLine().substring(1);  //ie, assigns "2022" to temp, if /2022 is in the buffer!
        year = Integer.parseInt(temp);
        boolean isValid = false;
        ////Create if-else if to look for when:
        ////Section 1, day is less than 1
        if (day < 0){
            output = "Cannot have less than 1 day in a month";
        }   
        ////Section 2, day is larger than 31
        else if (day > 31){
            output = "Can never have more than 31 days in a month";
        }
        ////Section 3, btw 1 and 31 days, can use a switch that evaluates months with intentional bleed through
        else{  
            switch(month){
                ////Cases for all 31 day months
                case 1:
                    isValid = true;
                    
                case 3: 
                    isValid = true;
                    
                case 5:
                    isValid = true;
                    
                case 7:
                    isValid = true;
                    
                case 8:
                    isValid = true;
                    
                case 10:
                    isValid = true;
                    
                case 12:
                    isValid = true;
                    break;
                
                ////Cases for all 30 day months
                case 4:
                    if(day > 30){
                            output = "This month can't have more than 30 days";
                        }
                            
                        else {
                            isValid = true;
                        }
                        
                case 6:  
                    if(day > 30){
                        output = "This month can't have more than 30 days";
                    }
                            
                    else {
                        isValid = true;
                    }
                    
                case 9:
                    if(day > 30){
                            output = "This month can't have more than 30 days";
                        }
                            
                        else {
                            isValid = true;
                        }
                        
                case 11:
                    if(day > 30){
                            output = "This month can't have more than 30 days";
                        }
                            
                        else {
                            isValid = true;
                        }
                    break;
                        
                    
                ////This is February
                case 2: 
                        boolean isLeapYear = false;
                        if(year%400==0 || (year%4==0 && !(year%100==0))){  ////Carefully look at || and && combo
                            isLeapYear = true;
                        }
                            if (isLeapYear){ ////use isLeapYear flag
                                if(day <=29){
                                    isValid = true;
                                }
                                else{
                                    output = "Cannot have 30 or more days in a leap year";
                                }
                                
                            }
                            else{  ////non-leap year
                                if(day <=28){
                                    isValid = true;
                                }
                                else{
                                    output = "Cannot have 29 days or more in a non-leap year";
                                }
                                    
                            }
                        break;
                    ////end case 2:
                
                default:
                    output = "Months must be between 1 and 12";
            }////End of switch
        }////End of else section for multibranch if-else if
        
        //// Output section using isValid flag
        if (isValid){ ////if isValid is true statement below will run
            System.out.println(month + "/" + day + "/" + year + " is a valid date");
        }
        else{
            //Print month/day/year is not a valid date. + output
            System.out.println(month + "/" + day + "/" + year + " is not a valid date. " + output);
        }
            
    }////end main
}////end class
