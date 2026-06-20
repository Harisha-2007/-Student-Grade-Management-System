import java.util.*;
public class Student {
public static void main (String[] args)
{
    Scanner sc=new Scanner(System.in);
    String Name=sc.nextLine();
    int sub1=sc.nextInt();
    int sub2=sc.nextInt();
    int sub3=sc.nextInt();
    double avg=(sub1+sub2+sub3)/3;
    String grade;
    if (avg >= 90) {
        grade = "A";
    } else if (avg >= 80) {
        grade = "B";
    } else if (avg >= 70) {
        grade = "C";
    } else 
    {
        grade = "Fail";
    }
    System.out.println("Name: "+ Name);
    System.out.println("Average: "+avg);
    System.out.println("Grade: " + grade);
}
}

