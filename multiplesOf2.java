
public class multiplesOf2
{
    public static void main(String[]args)
    {
        
        System.out.println("using for Loop:\n");
        for(int i=2;i<21;i+=2)
        {
            System.out.println(i);
        }
        
        System.out.println("using while Loop:\n");
        int j=2;
        while (j<=20)
        {
                System.out.println(j);
                j+=2;
        }
        
        System.out.println("using for Loop:\n");
        j=2;
        do
        {
                    System.out.println(j);
                    j+=2;
        }
        while(j<21);
    }
}