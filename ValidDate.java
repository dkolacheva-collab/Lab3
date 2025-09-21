import java.util.Scanner;

/**
 * ValidDate asks:
 * 1) Create a Scanner to get user input.
 * 2) Read a String from the keyboard and test whether it contains a valid date.
 * 3) The input date has to have the format mm/dd/yyyy.
 * 4) Display the date and a message that indicates whether the date is valid or not valid.
 * 5) Close Scanner.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 9/21/2025
 */

public class ValidDate {
    public static void main (String[] args){
        int month, day, year; ////int vars for month, day, year
        String temp, output = ""; ////String vars for temp, output ////create a blank output, output = "";
        
        ////Create a Scanner object
        Scanner keyboard = new Scanner(System.in);
        
        keyboard.useDelimiter("/"); ////Update delimiter to "/"
        
        ////Message to have users enter date in mm/dd/yyyy format
        System.out.print("Enter date in mm/dd/yyyy format: ");
        
        month = keyboard.nextInt(); ////use Scanner object to assign month
        day = keyboard.nextInt(); ////use Scanner object to assign day
        temp = keyboard.nextLine().substring(1);  ////ie, assigns "2022" to temp, if /2022 is in the buffer!
        year = Integer.parseInt(temp); ////use Integer wrapper class to convert temp to int, year = Integer.parseInt(temp)
        
        boolean isValid = false; ////create an isValid flag set to false;
        
        ////Create if-else if to look for when:
        ////Section 1, day is less than 1
        if (day < 1){
             output = " Cannot have less than 1 day in any month.";
             ////Update output to something like - Can never have less than 1 day in a month.
        }

        ////Section 2, day is larger than 31
        else if (day > 31){
            output = " Cannot have more than 31 days in any month.";
            ////Update output to something like - Can never have more than 31 days in a month.
        }

        ////Section 3, btw 1 and 31 days, can use a switch that evaluates months with intentional bleed through
        else{  
            switch(month){
                ////Cases for all 31 day months ////fill in other cases for months with 31 days
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    if (day>31){ ////Update output to something like - Cannot have more than 31 days in any month.
                        output = " Cannot have more than 31 days in any month.";
                    }
                    
                    else{
                        isValid = true; ////update isValid to true
                    }
                    break; ////prevent bleed through here with ?
                
                ////Cases for all 30 day months
                case 4:
                case 6:
                case 9:
                case 11:
                        if(day>30){ ////Update output to something like - Cannot have 31 days in this month.
                           output = " Cannot have 31 days in this month."; 
                        }
                        
                        else{
                            isValid = true; ////update isValid to true
                        }
                        break; ////prevent bleed through here with ?
                    
                ////This is February
                case 2: 
                        ////create isLeapYear flag and set to false
                        boolean isLeapYear = false;
                        if(year%400==0 || (year%4==0 && year%100!=0)){ ////Carefully look at || and && combo
                            isLeapYear = true; ////update isLeapYear flag to true
                        }
                            if (isLeapYear){ ////use isLeapYear flag
                                if(day>29){ ////Update output to something like - Can not have 30 or more days in a leap year.
                                    output = " Cannot have 30 or more days in a leap year.";
                                }
                                
                                else{
                                    isValid = true; ////Update isValid to true
                                }
                            
                            }
                            else{  ////non-leap year
                                if(day>28){ ////Update output to something like - Can not have 28 or more days in a non-leap year.
                                    output = " Cannot have 29 or more days in a non-leap year.";
                                }
                                
                                else{
                                    isValid = true; ////Update isValid to true
                                }
                            }
                            break; ////prevent bleed through here with ?
                            ////end case 2:
                        ////Default case if month is not between 1 and 12
                        default: ////Update output to something like - Months must be btw 1 and 12.
                            output = " Months must be between 1 and 12."; 
            }////End of switch
        }////End of else section for multibranch if-else if
        
        //// Output section using isValid flag
        if (isValid) { ////Print month/day/year is a valid date.
            System.out.println(month + "/" + day + "/" + year + " is a valid date.");
        } ////if isValid is true statement below will run
        
        else{ ////Print month/day/year is not a valid date. + output
            System.out.println(month + "/" + day + "/" + year + " is not a valid date." + output);
        }
        keyboard.close();
        }////end main
    }////end class
