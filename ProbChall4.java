import java.util.Scanner;

/**
 * ProbChall_4 asks:
 * 1) Create a Scanner to get user input.
 * 2) Write a program that has variables to hold three test scores.
 * 3) Assign the values entered to the variables.
 * 4) Display the average of the test scores and the letter grade assigned.
 * 5) Close Scanner.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 9/21/2025
 */
public class ProbChall4
{
    public static void main (String[] args){
        int exam1, exam2, exam3; ////int vars for 3 exams (ie exam1)
        double average; ////double var for avg
        char grade; //char var for grade
        
        ////get user input for each exam via Scanner. 
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Enter Exam 1 score: ");
        exam1 = keyboard.nextInt(); 
        
        System.out.print("Enter Exam 2 score: ");
        exam2 = keyboard.nextInt();
        
        System.out.print("Enter Exam 3 score: ");
        exam3 = keyboard.nextInt();
        
        ////figure out average, make sure you generate a double by casting with (double) or using 3.0 in denominator
        average = (double) (exam1 + exam2 + exam3) / 3; ////or average = (exam1 + exam2 + exam3) / 3.0;
        
        //Create Multibrach if-else if based on scores that sets appropriate letter grade (char) for each branch
        if (average >= 90){
            grade = 'A';
        }
        else if (average >= 80){
            grade = 'B';
        }
        else if (average >= 70){
            grade = 'C';
        }
        else if (average >= 60){
            grade = 'D';
        }
        else{
            grade = 'F';
        }
        
        ////console output
        ////Use printf along with %c and %.1f placeholders so that average is 1 decimal place and letter grade is on next line    
        System.out.printf("With an average score of: %.1f%n", average);
        System.out.printf("Your grade is: %c%n", grade);
        
        keyboard.close();
    }////end main
}////end class
