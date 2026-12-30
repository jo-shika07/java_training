import java.util.Scanner;

class Main
{
public static void main(String args[]) // args is an array object
{        
System.out.println("Auto Unboxing : ");
Integer i1=new Integer(15);  // Wrapper class object
int i=i1; // Primitive type
System.out.println(i);

Float f1=new Float(12.50f);
float f=f1;
System.out.println(f);

Character c1=new Character('N');
char c=c1;
System.out.println(c);
}
} 