class InsufficientFundsException extends Exception{
    public InsufficientFundsException(String msg){
        super(msg);
    }
    
}
class BankExample{
    String name;
    int inbal;
    public BankExample(String name, int inbal){
        this.name=name;
        this.inbal=inbal;
    }
    public void withdraw(int amount) throws InsufficientFundsException
    {
    if(amount>inbal){
        throw new InsufficientFundsException("not having enough funds");
    }
    System.out.println("withdraw success");
    inbal-=amount;
    System.out.println("balance is:"+inbal);
    }
}
class MyException{
    public static void main(String args[])
    {
        BankExample obj=new BankExample("divya",5000);
        try{
            obj.withdraw(60000);
        }
        catch(InsufficientFundsException e){
            System.out.println(e);
        }
        finally{
            System.out.println("Thankyou visit again");
        }

    }
}