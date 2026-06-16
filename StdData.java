class Student
{
    int id;
    String name;
    String email;
    String branch;
    static String college="bits";

    public Student(int id,String name,String email,String branch,String college)
    {
        this.id=id;
        this.name=name;
        this.email=email;
        this.branch=branch;

    }
    public void displayDetails()
    {

    System.out.println("Id is:"+this.id);
    System.out.println("Name is:"+this.name);
    System.out.println("Email is:"+this.email);
    System.out.println("Branch is:"+this.branch);
    System.out.println("College is:"+Student.college);
    System.out.println("--------------------");
        }    }
    public class StdData{
        public static void main(String args[])
        {
            Student s1=new Student(100,"Divya","divya@gmail.com","csm","bits");
            Student s2=new Student(101,"Moonu","moonu@gmail.com","eee","bits");
            
            s1.displayDetails();
            s2.displayDetails();
            
        }
    }
