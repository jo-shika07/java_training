import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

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
sc.nextInt();
ArrayList<String> lst1=new ArrayList<>();
System.out.print("Enter No : ");
sc.nextInt();
for(int i=1;i<=no;i++)
{
System.out.print("Enter Elements " + i + " : ");
lst1.add( sc.next());
}

List obj=new ArrayList();
obj.add(lst);
obj.add(lst1);

for(Object o:obj)
   System.out.println(o.toString());
}  }
// To Store Multiple Datatype into an ArrayList