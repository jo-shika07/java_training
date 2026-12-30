class Emp // Emp - name of class
{
int eno,sal; // instance variable
String ename; // instance variable
void input(int e,int s,String na)
{
eno=e;
sal=s;
ename=na;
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
Emp  e =new Emp() ; // new operator keyword create an instance
e.input(4001,200000,"ARULNEETHI");
e.display();
}}