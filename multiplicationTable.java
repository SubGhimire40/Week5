import java.util.Scanner;

public class multiplicationTable
{
    public static void main(String[]args)
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number to make multiplication table: ");
        int num = scan.nextInt();
        
        for(int i =1; i<=10; i++)
        {
            System.out.println(num + " x "+ i + "=" + num*i);
        }
    }
}