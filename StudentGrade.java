import java.util.*;

class InvalidGradeException extends Exception {
    public InvalidGradeException(String message) {
        super(message);
    }
}
public class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Enter the marks:");
            int marks = sc.nextInt();   

            if (marks > 100) {
                throw new InvalidGradeException("Invalid grade! Marks cannot exceed 100.");
            } else if (marks < 0) {
                throw new InvalidGradeException("Invalid grade! Marks cannot be negative.");
            }

            System.out.println("Marks entered: " + marks);
        } 
        catch (InvalidGradeException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } 
        catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid number.");
        }

        sc.close();
    }
}
