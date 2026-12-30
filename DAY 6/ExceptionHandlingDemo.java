import java.util.Scanner;

class Main
{
public static void main(String args[])
{         
Scanner sc=new Scanner(System.in);
System.out.print("Enter No : ");
int a=sc.nextInt();
try
{
int c=a/0;
System.out.println("Ans1 : " + c);
}
catch(Exception ex)
{
System.out.println(ex.getMessage()); // information
int c=a/2; // solution
System.out.println("Ans2 : " + c);
}
System.out.println("Hello....");
}}  
// Exception predefined class
// Stored in java.lang package