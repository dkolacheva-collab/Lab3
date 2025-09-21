import java.util.Scanner;

/**
 * Sorting asks:
 * 1) Create a Scanner to get user input.
 * 2) Input three non-negative integers (1,2,3) in any order.
 * 3) Display numbers in increasing order.
 * 4) Close Scanner.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 9/21/2025
 */

public class Sorting
{
    public static void main (String[] args){
        ////int vars for each number (ie n1) and ints for low, med, high
        int n1, n2, n3;
        int low = 0, med = 0, high = 0;
        
        ////Create a Scanner object
        Scanner keyboard = new Scanner(System.in);
        
        ////Create an input message and use Scanner object collect 3 numbers to be sorted
        System.out.print("Enter first non-negative integer: ");
        n1 = keyboard.nextInt();
        
        System.out.print("Enter second non-negative integer: ");
        n2 = keyboard.nextInt();
        
        System.out.print("Enter third non-negative integer: ");
        n3 = keyboard.nextInt();
        
        ////Look for when n1 is smallest section
        if ((n1<=n2) && (n1<=n3)){ 
            low = n1;////set n1 to low
            if (n2<=n3){////figure out if n2 is smaller or equal to n3, 
                med = n2; ////if true n2 is ?, n3 is ?
                high = n3;
            }
            else { ////else n2 is ?, n3 is ?
                med = n3;
                high = n2;
            }
        }
        
        ////Above n1 is smallest, now we need to figure out when n2 is smallest section
        else if (n2<=n1 && n2<=n3){ ////n2 is smallest
            low = n2;////set n2 to low
            if (n1<=n3){////figure out if n1 is smaller or equal to n3, 
                med = n1; ////if true n1 is ?, n3 is ?
                high = n3;
            }
            else { ////else n1 is ?, n3 is ?
                med = n3;
                high = n1;
            }
        }
        ////Above are n1 and n2 smallest sections.  Therefore, by default (else) only n3 is left to be the smallest
        else { ////n3 is smallest
            low = n3;////set n3 to low
            if (n1<=n2){ ////figure out if n1 is smaller or equal to n2
                med = n1;////if true n1 is ?, n2 is ?
                high = n2;
            }
            else { ////else n1 is ?, n2 is ?
                med = n2;
                high = n1;
            }
        }
        
        ////Message that says - The inputs sorted smallest to largest are: <low> <med> <high>
        System.out.println("The inputs sorted smallest to largest are: " + low + " " + med + " " + high);
        
        keyboard.close();
    }////end main
}////end class
