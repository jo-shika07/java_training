import java.util.*;
class Main{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = sc.nextInt();
        for(int i=num;i>=1;i--){
            for(int s=i;s<=num;s++){
                System.out.print(" ");
            }
                for(int j=1;j<=i;j++){
                    System.out.print(j+" ");
                }
            System.out.println();
    }
        for(int i=0;i<=num;i++){
            for(int s=i;s<=num;s++){
                System.out.print(" ");
            }
                for(int j=1;j<=i;j++){
                    System.out.print(j+" ");
                }
            System.out.println();
        }
       
}
}