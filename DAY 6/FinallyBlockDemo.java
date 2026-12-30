class Main
{
public static void main(String args[])
{         
try
{
int a=10;
int b=0;
int c=a/b;
System.out.println("c is : " + c);
} 
catch(ArithmeticException ex)
{
System.out.println("Divide by zeroooo error");
}
finally
{
System.out.println("After Catch Block");
}
}  
 }