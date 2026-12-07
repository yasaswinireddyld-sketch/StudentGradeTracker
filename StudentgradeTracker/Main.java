import java.util.Scanner;
import java.util.ArrayList;
public class Main
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Student> students=new ArrayList<>();
        while(true)
        {
        System.out.println("=====*** MENU ***=====");
        System.out.println("1.Add Student");
        System.out.println("2.View All Students");
        System.out.println("3.Generate Student Report");
        System.out.println("4.Exit");
        System.out.println("=======================");
        System.out.println("Enter Your Choice:");
        int Choice=sc.nextInt();
        switch(Choice)
        {
            case 1: System.out.println("Enter Student id:");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter Student Name:");
            String name=sc.next();
            sc.nextLine();
            System.out.println("Enter Java Marks:");
            double java=sc.nextDouble();
            System.out.println("Enter DBMS Marks:");
            double DBMS=sc.nextDouble();
            System.out.println("Enter Maths Marks:");
            double Maths=sc.nextDouble();
            Student S=new Student(id,name,java,DBMS,Maths);
            students.add(S);
            System.out.println("Student Added Successfully");
            break;
            case 2:
            if(students.isEmpty())
            {
                System.out.println("Student results Are Not Found!");
            }
            else
            {
                for (Student s :students)
                {
                    s.DisplayDetails();
                }
            }
            break;
            case 3:
                if(students.isEmpty())
                {
                    System.out.println("No Student records Are Avalible!");
                }
                else
                {
                    for (Student s :students)
                    {
                        GradeCalculator G=new GradeCalculator(s);
                        System.out.println("=========Student Report=========");
                        System.out.println("Student Id :"+s.getStudentid());
                        System.out.println("Student Name :"+s.getStudentName());
                        System.out.println("Total Marks:"+G.calculateTotal());
                        System.out.println("Average Marks:"+G.calculateAverage());
                        System.out.println("Highest Marks:"+G.findHighest());
                        System.out.println("Lowest Marks:"+G.findLowest());
                        System.out.println("Grade : "+G.GradeCalculate());
                        System.out.println("================================");
                    }
                }
                break;
                case 4:
                    System.out.println("Thank You for Using Student Grade Tracker");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice please Select choice From 1-4");


        }
        }



    }
}