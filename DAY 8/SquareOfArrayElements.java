import java.util.Arrays;
import java.util.stream.IntStream; // java, util, stream - paclages , IntStream - predefined class

class Main
{
public static void main(String args[])
{  
int[] arr={2,3,4,5,6};
Arrays.stream(arr).map(n-> n*n).forEach(System.out::println);
}  
} 