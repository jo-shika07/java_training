import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Enter the Character: ");
        int n = sc.next().charAt(0);
        if(n>='A' & n<='Z'){
            System.out.println("Capital Letter");
        }
        else if(n>='a' & n<='z'){
            System.out.println("Small Letter");
        }
        else if(n>='0' & n<='9'){
            System.out.println("Number");
        }
        else{
            System.out.println("Special Character");
        }
        sc.close();
    }
}