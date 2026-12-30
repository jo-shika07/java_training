import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - paclages , IntStream - predefined class

class Main
{
public static void main(String args[])
{  
int[] arr={50,10,5,2,40,7};
Arrays.stream(arr).filter(n-> n>=10).forEach(e->System.out.print(e+" "));
}  
} 