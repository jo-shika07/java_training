import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Enter the Character: ");
        int n = sc.next().charAt(0);
        switch(n){
          case'a':
          case 'e':
          case 'i':
          case 'o':
          case 'u':
          case 'A':
          case 'E':
          case 'I':
          case 'O':
          case 'U':
            System.out.println("vowel");
            break;
          default:{
              System.out.println("not a vowel");
          }
        }
    }
}