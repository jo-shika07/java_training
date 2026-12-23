import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Enter the number: ");
        int n = sc.nextInt();
        if(n>=0 & n<=9){
            System.out.println("Single Digit:");
        }
        else if(n>=10 & n<=99){
            System.out.println("Double Digit");
        }
        else if(n>=100 & n<=999){
            System.out.println("Triple Digit");
        }
        else if(n>=1000 & n<=9999){
            System.out.println("Four Digit");
        }
        else{
            System.out.println("Exceeding limit");
        }
        sc.close();
    }
}