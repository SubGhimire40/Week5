public class triangle2
{
    public static void main(String[] args)
    {
        int i=0,j=0,k=0;
        for(i=0;i<5;i++)
        {
            for(k=5;k>=i;k--)
            {
                System.out.println(" ");
            }
            
            for(j=0;j<=i;j++)
            {
                System.out.printf("%d",j+1);
            }
            System.out.println("\n");
        }
        
    }
}