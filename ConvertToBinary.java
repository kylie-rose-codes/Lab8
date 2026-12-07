import java.util.Scanner;
/**
 * Write a description of class ConvertToBinary here.
 *
 * @author Kylie Reckner
 * @version December 6, 2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Scanner keyboard = new Scanner(System.in);
        String input;
        System.out.print("Enter an integer in [0, " + Integer.MAX_VALUE + "] or done to end: ");
        input = keyboard.nextLine();
        while (!input.equalsIgnoreCase("done")){
            int number = Integer.parseInt(input);
            Stack<Integer> stack = new Stack<Integer>();
            if (number == 0){
                stack.push(0);
            }
            else{
                int quotient = number;
                while (quotient > 0){
                    stack.push(quotient % 2);
                    quotient = quotient / 2;
                }
            }
            System.out.print("The equal binary number is: ");
            while(!stack.isEmpty()){
                System.out.print(stack.pop());
            }
            System.out.println();
            System.out.println("\nPress Enter to continue");
            keyboard.nextLine();
            for(int i = 0; i < 50; i++){
                System.out.println();
            }
            System.out.print("Enter an integer in [0, " + Integer.MAX_VALUE + "] or done to end: ");
            input = keyboard.nextLine();
        }
        keyboard.close();
    }
}