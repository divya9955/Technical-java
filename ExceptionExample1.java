class ExceptionExample1
{
    public static void main(String args[])
    {
        int a=10;
        int b=0;
        try{
        System.out.println(a/b);
        }
        catch(ArithmeticException ae)
        {
            System.out.println("Cannot devided by Zero");

        }
        System.out.println("Bye");
    }
}