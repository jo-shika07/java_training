import java.util.Scanner;
class Emp // Emp - name of class
{
int eno,sal; // instance variable
String ename; // instance variable
void input(int eno,int sal,String ename)
{
this.eno=eno; // this refers current object
this.sal=sal;
this.ename=ename;
} 
void display()
{
System.out.println("Emp No : " + eno);
System.out.println("Emp Sal : " + sal);
System.out.println("Emp Name : " + ename);
}
} 

class Main
{
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
Emp e=new Emp();
System.out.print("Enter Name :");
String na=sc.nextLine();
System.out.print("Enter Regno :");
int r=sc.nextInt();
System.out.print("Enter Salary :");
int s=sc.nextInt();
e.input(r,s,na);
e.display();
}}