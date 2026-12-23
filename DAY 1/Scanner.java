import java.util.Scanner;
class Main{
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the Radius :");
        int r = sc.nextInt();
        float pi = 3.144f;
        float area = pi * r * r;
        System.out.println("Area is :"+area);
    }
}