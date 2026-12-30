import java.util.ArrayList;
import java.util.List;
import java.util.Scanner; 
class Main
{
public static void main(String args[])
{  
Scanner sc=new Scanner(System.in); 
List<String> csbs=new ArrayList<>();
csbs.add("VIDHYA VARSINI A");
csbs.add("VIDUL S");
csbs.add("VISHNU KARTHIKEYAN G");
csbs.add("VISITHRA R");
csbs.add("RAHUL D L");

List<String> ece=new ArrayList<>();
ece.add("BAAVANA SREE K S");
ece.add("BALA CHITRA V");
ece.add("DANUSHREE S");
ece.add("DHARANI N");
ece.add("DHARSHANA K G");
 
System.out.println("CSBS List : " +csbs ); 
System.out.println("ECE List : " +ece );   
List<List<String>> dept=new ArrayList<>();

dept.add(csbs);
dept.add(ece);
System.out.println("All List : " +dept );   
}  
} 