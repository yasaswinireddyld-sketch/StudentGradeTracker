import java.util.*;
class Student
{
   private int Studentid;
   private String StudentName;
   private double Java;
   private double Dbms;
   private double Maths;
    Student(int Studentid,String StudentName,double Java,double Dbms,double Maths)
    {
        this.Studentid=Studentid;
        this.StudentName=StudentName;
        this.Java=Java;
        this.Dbms=Dbms;
        this.Maths=Maths;
    }
    public int getStudentid()
    {
        return Studentid;
    }
    public String getStudentName()
    {
        return StudentName;
    }
    public double getJava()
    {
        return Java;
    }
    public double getDbms()
    {
        return Dbms;
    }
    public double getMaths()
    {
        return Maths;
    }
    public void setStudentid(int Studentid)
    {
        this.Studentid=Studentid;
    }
    public void setStudentName(String StudentName)
    {
        this.StudentName=StudentName;
    }
    public void setJava(double Java)
    {
        this.Java=Java;
    }
    public void setDbms(double Dbms)
    {
        this.Dbms=Dbms;
    }
    public void setMaths(double Maths)
    {
        this.Maths=Maths;
    }
    public void DisplayDetails()
    {
        System.out.println("==========Student Details========");
        System.out.println();
        System.out.println("Student Id :"+Studentid);
        System.out.println("Student Name:"+StudentName);
        System.out.println("Java Marks:"+Java);
        System.out.println("DBMS Marks:"+Dbms);
        System.out.println("Maths Marks:"+Maths);
        System.out.println("=================================");
    }
}