import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print(" Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter the Table: ");
        int b = sc.nextInt();
        for(int i=0;i<=a;i++)
          System.out.println(i+"*"+b+"="+(i*b));
    }
}
       