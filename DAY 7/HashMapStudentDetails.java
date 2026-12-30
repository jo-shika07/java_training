import java.util.HashMap;
import java.util.Scanner; 
class Main
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in);
// HashMap<Key,Value>
HashMap<Integer,String> stu=new HashMap<>();
stu.put(4001,"ARULNEETHI");
stu.put(4002,"AGHIL SIVASAMY");
stu.put(4004,"ASHWIN");
stu.put(4005,"BAVATHARSHINI");
stu.put(4006,"BHARATHISHANMUGAM");
System.out.println("Student Details : " +stu );  
System.out.println("Student Keys : " +stu.keySet() );  
System.out.println("Student Values : " +stu.values() );  
System.out.println("Contains Reg No : " +stu.containsKey(4004) );  
}  
}