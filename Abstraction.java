abstract class Bank
{
    //absract method
    absract public void loan(float perc);
    //no abstract method
    public void netBanking()
    {
        System.out.println("yet net baking service available");

    }
}
class HDEC extends Bank
{
    public void loan(float perc)
    {
     System.out.println("HDFC gives loan on"+perc+"ROI");
    }
}
class SBI extends Bank
{
    public void loan(float perc)
    {
     System.out.println("SBI gives loan on"+perc+"ROI");
    }
}

class Abstraction
{
    public static void main(String args[])
    {
        HDFC hobj= new HDFC();
        hobj.loan(6.9f);

        SBI sobj=new SBI();
        sobj.loan(19.5f);
        sobj.netBanking();
    }
}