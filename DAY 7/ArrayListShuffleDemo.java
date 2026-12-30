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
System.out.println("Students List : " +lst1);  
for(int i=1;i<=5;i++)
{ 
Collections.shuffle(lst1);
System.out.println("List after Shuffle : " + lst1);  
}  }}