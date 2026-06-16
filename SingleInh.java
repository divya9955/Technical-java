class Electronics
{
    public void turnOn()
    {
        System.out.println("Devices has Turned on");
    }
}

class SmartPhone extends Electronics{
    public void takeSelfie(){
        System.out.println("wow its nice picture!");
    }
}
class SingleInh{
    public static void main(String args[])
    {
        SmartPhone iphone=new SmartPhone();
        iphone.turnOn();
        iphone.takeSelfie();
    }
}