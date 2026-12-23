import java.util.*;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println(" Enter the Month: ");
        String n = sc.next();
        switch(n){
          case "Dec","Jan","Feb":
            System.out.println("Rainy");
            break;
          case "Mar","Apr","May":
            System.out.println("Summer");
            break;
          case "June","July","Aug":
            System.out.println("Autum");
            break;
          case "Sep","Oct","Nov":
            System.out.println("Winter");
            break;
          default:{
              System.out.println("not a month");
          }
        }
    }
}