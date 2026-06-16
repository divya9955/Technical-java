import java.util.*;
class CollectionExample{
    public static void main(String args[])
    {
        Stack<String> stack = new Stack<String>();
         stack.push("divya");
         stack.push("chitti");
         stack.push("maggi");
         stack.push("kushi");
         stack.push("akkiii");

         //stack.pop();
         System.out.println(stack);
         System.out.println(stack.size());
         System.out.println(stack.isEmpty());
         System.out.println(stack.peek());
         System.out.println(stack.indexOf("divya"));




    }
}