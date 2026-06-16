import java.util.Scanner;
class Xpattern{
    public static void main(String args[])
    {
        int i,j;
        for(int i=0;i<=n;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(i==j || i+j==n-1)
                {
                System.out.print('*');
                }
                else
                {
                System.out.print(" ");
                }
            }
            System.out.println();
        }
        
    }
}