import java.util.Scanner;

public class calculator
{
    public static void main(String[]args)
    {
        Scanner scan = new Scanner(System.in);
        char inp;
        int operation;
        float num1,num2,result;
        do
        {
            System.out.println("Enter Num1: ");
            num1=scan.nextFloat();
            
            System.out.println("Enter num2: ");
            num2=scan.nextFloat();
            scan.nextLine();
            
            System.out.println("What operation Would you like to peform?\n'1' for addition\n'2' for difference\n'3' for product\n'4' for division\n");
            operation=scan.nextInt();
            scan.nextLine();
            switch (operation) {
                case 1:
                    result = num1 + num2;
                    System.out.println("The answer is: " + result);
                    break;
                case 2:
                    result = num1 - num2;
                    System.out.println("The answer is: " + result);
                    break;
                case 3:
                    result = num1 * num2;
                    System.out.println("The answer is: " + result);
                    break;
                case 4:
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("The answer is: " + result);
                    } else {
                        System.out.println("Error: Division by zero is not possible. Please try again.");
                    }
                    break;
                default:
                    System.out.println(" Unrecognized operation. Please use +, -, *, or /.");
                    break;
                }
            System.out.println("Do you want to try again??(Y/N)");
            inp = scan.nextLine().charAt(0);
            
        }while(inp=='y' || inp=='Y');
    }
}