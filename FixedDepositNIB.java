import java.util.Scanner;

/**
 * @author (Subham Ghimire)
 * @version (06-12-2025)
 */
public class FixedDepositNIB
{
    public static void main(String[] args)
    {
    
        Scanner scan = new Scanner(System.in);
    
        double principle, maturityAmount, finalAmount;
        float annualRate, fee, monthlyRate, feeRate = 0.005f;
        int count = 0;
        int years, months;
        char YesNo;
    
        while(count == 0)
        {
            count = 0;
            
            do
            {
                System.out.println("Enter Principle Amount: ");
                principle = scan.nextDouble();
                if(principle < 1000)
                {
                    System.out.println("\nMinimum Principle is Rs. 1000. Please Input Again!!");
                }
            }while(principle < 1000);
            
            do
            {
                System.out.println("Enter Annual Rate: ");
                annualRate = scan.nextFloat();
                if(annualRate < 8.00 || annualRate > 12.00)
                {
                    System.out.println("\nRate must range within 8-12%. Please Input Again!!");
                }
            }while(annualRate < 8.00 || annualRate > 12.00);
            
            do
            {
                System.out.println("Enter Time (Years): ");
                years = scan.nextInt();
                if(years > 5)
                {
                    System.out.println("FD cannot be places longer than 5 years. Please Input Again!!");
                }
            }while(years > 5);
            scan.nextLine();
            
            monthlyRate = (annualRate / 100f) / 12.00f;
            months = years * 12;
            maturityAmount = principle * Math.pow((1 + monthlyRate), months);
            fee = (float)(principle * feeRate);
            finalAmount = maturityAmount - fee;
            
            System.out.println("\n****************************************************************");
            System.out.printf("\nPrinciple Amount: \tRs. %.2f", principle);
            System.out.printf("\nRate (Monthly): \t\t%.2f", monthlyRate * 100f ); System.out.println("%");
            System.out.printf("Time (In Months): \t%d", months);
            System.out.printf("\nMaturity Amount: \tRs. %.2f", maturityAmount);
            System.out.printf("\nProccessing Fee: \tRs. %.2f", fee);
            System.out.printf("\nFinal Amount: \t\tRs. %.2f", finalAmount);
            System.out.println("\n****************************************************************");
            
            do
            {
                System.out.println("\nWould you like to calculate one more time (Y/N)?");
                YesNo = scan.nextLine().charAt(0);
                if(YesNo == 'y' || YesNo == 'Y')
                {
                    System.out.println("\nPlease Wait...\n");
                }
                else if(YesNo == 'n' || YesNo == 'N')
                {
                    count++;
                }
                else
                {
                    System.out.println("\nInvalid Input!!! Please try Again!!!\n");
                }
            }while((YesNo == 'y' || YesNo == 'Y' || YesNo == 'n' || YesNo == 'N') == false);
        }
    }
}