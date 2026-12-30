import java.util.Arrays;
class Main
{
public static void main(String args[])
{  
int arr[]={10,20,30,40,50};
Arrays.stream(arr).forEach(System.out::println );   
}  
} 
// :: - scope resolution operator. Always it used before method name.