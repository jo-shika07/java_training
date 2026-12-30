class Main
{
public static void main(String args[]) // args is an array object
{         
int i=0;
long l=0L;
float f=0.0f;
double d=0.0D;

System.out.println("Narrowing");
Float f1=new Float("23.50"); // calling constructor 
i=f1.intValue();
System.out.println(i);

// store a Double String type into a long primitive type
Double d1=new Double("25.50123"); // calling constructor 
l=d1.longValue();
System.out.println(l);

}
}  