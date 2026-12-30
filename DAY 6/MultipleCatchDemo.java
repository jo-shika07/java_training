class Main
{
public static void main(String args[])
{         
try
{
int arr[]={10,5};
int b=5;
int c=arr[0]/(arr[2]-b);
System.out.println("c is : " + c);
}
catch(ArrayIndexOutOfBoundsException ex)
{
System.out.println("Indexxxx Error");
}
catch(ArithmeticException ex)
{
System.out.println("Divide by zeroooo error");
}
}  
 }