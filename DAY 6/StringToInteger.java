import java.util.Scanner;

class Main
{
public static void main(String args[])// Step 1
{       
Scanner sc=new Scanner(System.in);
System.out.print("Enter a : ");
String a=sc.next(); // 10 

System.out.print("Enter b : ");
String b=sc.next(); // 5

int Ans=Integer.parseInt(a)+Integer.parseInt(b); // 15
System.out.println("Answer is : " + Ans);
}
}