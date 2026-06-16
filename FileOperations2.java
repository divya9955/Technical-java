import java.io.*;
class FileOperations2
{
    public static void main(String args[])
    {
        try{
        File file=new File("moon.txt");
        FileWriter writer=new FileWriter(file);
        writer.write("hellooo Divyaaa! Happy to see youu\n");
        writer.close();
        System.out.println("data written successfully");
        }
        catch(IOException e){
            System.out.println("issue while writing  the file");

        }
    }
}