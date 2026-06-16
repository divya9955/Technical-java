class NullPointerEx1
{
    public static void main(String args[])
    {
        String s="moonuu";
        
        try{
        System.out.println(s.length());
        }
        catch(NullPointerException ne)
        {
            System.out.println("string is empty");

        }
        finally{
        System.out.println("Bye");
    }
}
}
