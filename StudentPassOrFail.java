import java.util.*;
public class StudentPassOrFail
{
public static void main(String x[])
{

Scanner sc=new Scanner(System.in);
int score=50;
System.out.println("Enter students score:");
score=sc.nextInt();

if (score>=40)
{
System.out.println("The student is pass");
}
else
{
System.out.println("The student is fail");
}
}
}