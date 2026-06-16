class PasswordValidation{
    public static void main(String args[])
    {
        string s="Bits@8924";
        char[] chr =s.tocharArray();
        int ucount=0,lcount=0,dcount=0,scount=0;

        if(len>=8)
        {
            for(ch c:chr)
            {
                if(c>='A' && c<='Z')
                {
                    ucount++;
                }
                else if(c>='a' && c<='z')
                {
                    lcount++;
                }
                else if(c>='0' && c<='9')
                {
                    dcount++;
                }
                else{
                    scount++;
                }


            }
            
        }
        else
        {
            System.out.println("length is less then 8");
        }
        if(len>8 && ucount>0 && lcount>0 && dcount>0 && scount>0)
        {
            System.out.println("valid");

        }
        else{
            System.out.println("Invalid");
        }
        
        


        
    }
}