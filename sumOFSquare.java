
public class sumOFSquare
{
    public static void main(String[]args)
    {
        int i,j=0,sum=0;
        for(i=0; i<10;i++)
        {
            j = i*i;
            System.out.println(j);
            sum+=j;
        }
        System.out.println("\nthe sum is:\n" + sum);
    }
}