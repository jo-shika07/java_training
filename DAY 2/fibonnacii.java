import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print(" Enter a: ");
        int a = sc.nextInt();
        int f1=0, f2=1, f3=0;
        for(int i=0;i<a;i++){
          System.out.print(f1+" ");
          f3=f1+f2;
          f1=f2;
          f2=f3;
        }
      sc.close();
    }
}