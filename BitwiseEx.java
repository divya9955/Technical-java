class BitwiseEx
{
    public static void main(String args[])
    {
        int a=5,b=7;
        System.out.println("Before swap a is:"+a+" and b is :"+b );
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swap a is:"+a+"and b is :"+b);
    }
}