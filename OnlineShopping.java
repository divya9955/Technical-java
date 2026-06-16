import java.util.*;
class OnlineShopping
{
    public static void main(String rags[])
    {
        Scanner sc=new Scanner(System.in);
        String newItem=sc.nextLine();
    
        List<String> product=new ArrayList<String>();
        product.add("mobile");
        product.add("ac");
        product.add("tv");
        product.add("fridge");

        boolean there=false;       
        for(String ele:product){
            if(ele.equals(newItem)){
                there=true;
                break;

            }
            
        }
        if (there==true){
            System.out.println("Already exist");
        }
        else{
            product.add(newItem);
            System.out.println("added successfully");
        }

        /*if(product.contains(newItem)){
            System.out.println("item already exist");
        }
        else{
            product.add(newItem);
            System.out.println("item added successfully");
            System.out.println(product);
        }*/
        

        //product.remove("fridge");
        //product.remove(0);
        //if(product==)
        //System.out.println(product.isEmpty());
        //System.out.println(product);

    }
}