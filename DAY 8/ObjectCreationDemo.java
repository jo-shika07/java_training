class Emp // Emp - name of class
{
void display()
{
System.out.println("From method");
}
} 
class Main
{
public static void main(String args[])
{
Emp  e =new Emp() ; // new operator keyword create an instance
e.display();
}}