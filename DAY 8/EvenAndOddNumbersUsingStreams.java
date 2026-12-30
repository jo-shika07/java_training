import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - paclages , IntStream - predefined class

class Main
{
public static void main(String args[])
{  
int arr[]=IntStream.range(1,50).toArray();
int res[]=Arrays.stream(arr).filter(n->n%2==0).toArray();
System.out.println(Arrays.toString(res));

// For Odd Number
Arrays.stream(arr).filter(n->n%2!=0).forEach(System.out::println);

}  
}  