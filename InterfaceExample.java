interface Animal
{
    int legs=4;
    public void eat();
    public void sound();
}

class Cat implements Animal{
    public void eat()
    {
        System.out.println("Cat eats Fish..");
    }
    public void sound(){
        System.out.println("Meoow");
    }
}
class Lion implements Animal{
    public void eat()
    {
        System.out.println("Lion eats Flesh");
    }
    public void sound(){
        System.out.println("Roar");
    }
    public void hasLegs()
    {
        System.out.println("Lion has:"+legs+"legs");
    }
}
class interfaceExample{
    public static void main(String args[])
    {
        Lion lobj=new Lion();
        lobj.eat();
        lobj.sound();
        lobj.hasLegs();
    }
}
