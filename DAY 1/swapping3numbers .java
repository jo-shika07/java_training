public class SwapThreeNumbers {
    public static void main(String[] args) {
        int a = 5, b = 10, c = 15;
        System.out.println("Before swapping: a = " + a + ", b = " + b + ", c = " + c);
        a = a + b + c;
        b = a - b - c; 
        c = a - b - c; 
        a = a - b - c; 
        System.out.println("After swapping: a = " + a + ", b = " + b + ", c = " + c);
    }
}
