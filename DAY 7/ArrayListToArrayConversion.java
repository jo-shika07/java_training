import java.util.ArrayList;
import java.util.Scanner; 
class Main
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in);
ArrayList<String> lst=new ArrayList<>();
lst.add("AA");
lst.add("BB");
lst.add("CC");
lst.add("DD");

String[] arr = new String[lst.size()];
lst.toArray(arr); // Converting ArrayList to Array
for(String a:arr)
System.out.println("Name : " +a );  
}  
}