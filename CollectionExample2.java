import java.util.*;
class CollectionExample2
{
    public static void main(String args[])
    {
        LinkedList<Integer> lis=new LinkedList<Integer>();
        lis.add(90);
        lis.add(80);
        lis.add(70);
        lis.add(60);
        lis.add(2,100);
        System.out.println(lis);

        for(int i=lis.size()-1;i>=0;i--){
            System.out.println(lis.get(i));
        }

    }
}