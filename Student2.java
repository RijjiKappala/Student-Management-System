import java.util.ArrayList;

class Student2
{
    private int Id;
    private String Name;
    private int Age;
    private String Branch;
    private double Marks;
    public Student2(int Id,String Name,int Age, String Branch,double Marks)
    {
        this.Id=Id;
        this.Name=Name;
        this.Age=Age;
        this.Branch=Branch;
        this.Marks=Marks;
    }

    public String getName()
    {
        return Name;
    }
    public void setName(String Name)
    {
        this.Name=Name;
    }
    public void display()
    {
        System.out.println("Id:"+Id);
        System.out.println("Name:"+Name);
        System.out.println("Age:"+Age);
        System.out.println("Branch:"+Branch);
        System.out.println("Marks:"+Marks);
    }

    public static void main(String[] args)
    {
        ArrayList<Student2> students= new ArrayList<>();
        Student2 s1=new Student2(101, "Rijji", 20, "ECE", 78);
        Student2 s2=new Student2(102, "Ravi", 21, "CSE", 85);
        Student2 s3=new Student2(103, "Sita", 20, "EEE", 90);
        students.add(s1);
        students.add(s2);
        students.add(s3);
        System.out.println("***Student-1***");
        students.get(0).display();
        System.out.println("***Student-2***");
        students.get(1).display();
        System.out.println("***Student-3***");
        students.get(2).display();
    }
}
