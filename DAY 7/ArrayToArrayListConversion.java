import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.Arrays;
class Main
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in);
String[] s={"CC","BB","AA","DD","EE"};

ArrayList<String> lst=new ArrayList<>(Arrays.asList(s)); // Converting an String Array as ArrayList
Collections.sort(lst);
System.out.println("List after Shuffle : " + lst);  
Collections.reverse(lst);
System.out.println("List after Sort : " +lst );  
}  
}