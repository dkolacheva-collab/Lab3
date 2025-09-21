import java.util.Scanner;

/**
 * ProbChall_1 asks:
 * 1) Create a Scanner to get user input.
 * 2) Enter a number within the range of 1 through 3 to convert to Roman numeral.
 * 3) If number is outside the range, display an error message.
 * 4) Close Scanner.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 9/21/2025
 */
public class ProbChall_1
{
    public static void main (String[] args){
        ////Create an int to be used for the switch
        int number;
        
        ////Create a Scanner object tied to the keyboard
        Scanner keyboard = new Scanner(System.in);
        
        ////Message to the user, what do you want them to enter
        System.out.print("Enter a number between 1 and 3 and I will convert to Roman numeral: ");
        number = keyboard.nextInt();////Use Scanner object to assign value to int created in 15 above
        
        switch(number){
            case 1:
            ////Message to user saying # converted to Roman Numeral is ?
                System.out.println("1 converted to Roman numeral is I");
                break; ////If you don't have this, you will bleed through to other cases
            
            ////Repeat for cases 2&3
            case 2:
                System.out.println("2 converted to Roman numeral is II");
                break;
            
            case 3:
                System.out.println("3 converted to Roman numeral is III");
                break;
            
            ////What can you use as a catch all if the user does not enter a number from 1->3
            default: //Message to user indicating <input-what was entered> + was not not a valid number, must be btw 1->3
                System.out.println(number + " " + "is not a valid number, must be between 1 and 3");
                
            keyboard.close();
            //Not that you need this here since you will not be able to bleed thru, but it is considered proper
        }
    }
}
