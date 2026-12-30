import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

class Main
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in);
System.out.print("Enter No : ");
int no=sc.nextInt();
sc.nextLine();
ArrayList<String> lst1=new ArrayList<>();
for(int i=1;i<=no;i++)
{
System.out.print("Enter Name " + i + " : ");
lst1.add( sc.nextLine());
}
System.out.println("Students List : " +lst1); // display list as Python list
System.out.print("Enter name to remove : " );
lst1.remove(sc.nextLine());
System.out.println("List after removed students : " + lst1);
Collections. sort(lst1);
System.out.println("List after Sorted students : " + lst1);
Collections. reverse(lst1);
System.out.println("List after reversed students : " + lst1); 
 System.out.println("Total students : " + lst1.size()); 
 System.out.print("Enter index to get Student: ");
int idx=sc.nextInt();
 System.out.print("Searched Student : " + lst1.get(idx)); 
}  }