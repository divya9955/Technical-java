import java.util.Scanner;
class Temperature
{
    Scanner sc=new Scanner(System.in);
    System.out.println("temp:?")
    String temp=sc.next();
    if(temp.equals("high"))
    {
        system.out.println("no");
    
    }

    else if(temp.equals("medium"))
    {
        system.out.println("cloudy:?");
        boolean cloudy=sc.nextBoolean();
        if(cloudy==true)
        {
            system.out.println("yes");
        }
        else{
            system.out.println("yes");
        }
    }
    else if(temp.equals("low"))
    {
        System.out.println("rainy:?");
        boolean rainy=sc.nextBoolean();
        if(rainy==true)
        {
            System.out.println("no");
        }
        else{
            System.out.println("yes");
        }
    }

    }
    }
    )
}