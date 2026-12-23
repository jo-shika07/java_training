import java.util.*;
class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter No: ");
        int no=sc.nextInt();
        int c = 1;
        for(int i = 0;i<no;i++) // outer for
        {
            for(int j = 0; j <= i ;j++) // inner for
            {
                if(j==0)
                {
                    c = 1;
                }
                else
                {
                    c=c * (i - j + 1) / j ;
                }
            System.out.print(c + " ");
            } // j++
        System.out.println();
        } //i++
    }
}                                                                                                            