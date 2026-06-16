import java.io.*;
class FileOperations
{
    public static void main(String args[])
    {
        File file=new File("moon.txt");
        try{
            if(file.createNewFile()){
                System.out.println("File"+file.getName()+"created successfully");
            }
            else{
                System.out.println("File is alreafy Exists"+file.getName());
            }
            
        }
        catch(IOException e){
            System.out.println("issue while creatinf the file");

        }
    }
}