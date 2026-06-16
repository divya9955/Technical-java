import java.util.*;
class SetExample{
    public static void main(String args[])
    {
        HashSet<Integer> s = new HashSet<Integer>();
        s.add(14);
        s.add(11);
        s.add(90);
        s.add(05);
        s.removeAll(s);
        System.out.println(s);

    }
}