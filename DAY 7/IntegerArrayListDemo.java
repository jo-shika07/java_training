import java.util.ArrayList;
import java.util.Scanner;

class Main
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in);
ArrayList<Integer> lst=new ArrayList<>();
System.out.print("Enter No : ");
int no=sc.nextInt();

for(int i=1;i<=no;i++)
{
System.out.print("Enter Elements " + i + " : ");
lst.add( sc.nextInt());
}

for(Object o:lst)
   System.out.println(o.toString());
}  }
// After a name if you find <> - Its consider as a generic type.
// within <> have to use either Wrapper class or user defined or pre defined class
// Should not use primitive types.