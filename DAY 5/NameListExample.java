import java.util.Scanner;

public class NameListExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter No : ");
        int no = sc.nextInt();
        sc.nextLine(); // Consumes the leftover newline character
        
        String[] NameList = new String[no]; // Proper Java array initialization
        
        for (int i = 0; i < no; i++) {
            System.out.print("Enter Name " + (i + 1) + " : ");
            NameList[i] = sc.nextLine();
        }
        
        for (int i = 0; i < no; i++) {
            System.out.println("Name " + (i + 1) + " : " + NameList[i]);
        }
        
        sc.close();
    }
}
