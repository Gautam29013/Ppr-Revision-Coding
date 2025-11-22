import java.util.Scanner;
public class Specific_Handling{
        public static void main(String[] args) {
            int[] marks = new int[3];
            marks[0] = 7;
            marks[1] = 56;
            marks[2] = 6;
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the index of the array:");
            int ind = sc.nextInt();

            System.out.println("Enter the number you want to divide with:");
            int number = sc.nextInt();

            try {
                System.out.println("The value at array index entered is: " + marks[ind]);
                System.out.println("The value of array value divided by number is: " + (marks[ind] / number));
            } 
            catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array index is out of bounds!");
                System.out.println(e);
            } 
            catch (ArithmeticException e) {
                System.out.println("Division by zero is not allowed!");
                System.out.println(e);
            }
            catch (Exception e) {
                System.out.println("An unexpected error occurred.");
                System.out.println(e);
            }
        }
}