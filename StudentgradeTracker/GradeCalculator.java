import java.util.*;
class GradeCalculator
{
    private Student student;
    GradeCalculator(Student student)
    {
        this.student=student;
    }
    public double calculateTotal()
    {
        double Total=student.getJava()+student.getDbms()+student.getMaths();
        return Total;
    }
    public double calculateAverage()
    {
        double Avg=calculateTotal()/3;
        return Avg;
    }
    public double findHighest()
    {
        return Math.max(student.getJava(),Math.max(student.getDbms(),student.getMaths()));
    }
    public double findLowest()
    {
        return Math.min(student.getJava(),Math.min(student.getDbms(),student.getMaths()));
    }
    public String GradeCalculate()
    {
        double avg=calculateAverage();
        if(avg>=90)
        {
            return "A";
        }
        else if(avg>=80)
        {
            return "B";
        }
        else if(avg>=70)
        {
            return "C";
        }
        else if(avg>=60)
        {
            return "D";
        }
        else if(avg>=50)
        {
            return "E";
        }
        else 
        {
            return "F";
        }
    }
    
}
