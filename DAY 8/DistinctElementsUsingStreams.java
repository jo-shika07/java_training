import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - paclages , IntStream - predefined class

class Main
{
public static void main(String args[])
{  
int[] arr={10,20,30,10,50,10};
Arrays.stream(arr).distinct()
.forEach(e->System.out.print(e+" "));
}  
}  