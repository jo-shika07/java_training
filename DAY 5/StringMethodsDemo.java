import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ename = " Vijaya Nagarajan ";
        String company = "Zoho";
        String email = "vijaya@zoho.com";
        String password = "Java@123";
        String msg = "Welcome to Zoho Corporation";
        String fileName = "Resume.pdf";

        System.out.println("Length of Name : " + ename.length());
        System.out.println("Length of Name : " + ename.trim().length());
        ename = ename.trim();
        System.out.println("Last char of Name : " + ename.charAt(ename.length()-1));
        System.out.println("substring 1 :"+email.substring(7));
        System.out.println("substring 1 :"+email.substring(7,11));
        System.out.println("substring 1 :"+email.substring(7,ename.length()-1));
        System.out.println("substring 1 :"+email.substring(7,ename.length()-1));
        System.out.println("Starts With? "+ msg.startsWith("We"));
        System.out.println("Ends With? "+ msg.endsWith("pdf"));  
        System.out.println("--------------STRING COMPARISION--------------------");
	System.out.println(password=="Java@123");
	System.out.println(password.equals("Java@123"));
	System.out.println(password.equals("java@123"));
	System.out.println(password.equalsIgnoreCase("java@123"));
	System.out.println(email.replace("zoho","gmail"));
        String ipaddress="120.01.01.155";
            System.out.println(ipaddress.replace(".","-"));
        System.out.println(email.indexOf("@"));
        System.out.println(msg.lastIndexOf("o"));
        System.out.println(company.concat("pvt ltd"));
            
    }
}
