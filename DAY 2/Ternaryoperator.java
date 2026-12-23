import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Enter a:");
        int a = sc.nextInt();
        System.out.println(" Enter b:");
        int b = sc.nextInt();
        String ans=a>b?"a is big":"b is big";
        System.out.println("Answer:"+ans);
    }
}
       