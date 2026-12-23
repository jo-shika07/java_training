import java.util.Scanner;
class Prg1
{
public static void main(String args[])// Step 1
{
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter No: ");
    int n=sc.nextInt();
    int matrix[][]=new int[n][n];
    int r,c,num=1;
    for(r=0;r<(n+1)/2;r++) // Row
    {
    for(c=r;c<n-r;c++) // Fill top rows
    {
    matrix[r][c] = num++;
    } 
        for(c=r+1;c<n-r;c++) // Fill last cols
    {
    matrix[c][n-r-1] = num++;
    }
        for(c=n-r-2;c>=r;c--) // Fill last rows
    {
    matrix[n-r-1][c] = num++;
    }
        for(c=n-r-2;c>r;c--) // Fill first cols
    {
    matrix[c][r] = num++;
    }
    }
        System.out.println("(0,0)");
    int pp=0;
for(int i=0;i<n;i++)
{
    for(int j=0;j<n;j++)
    {
        if(matrix[i][j]%11 ==0)
        {
            pp++;
            System.out.println("(" + i + "," + j + ")");
        }
    }
}
System.out.println("Total Powerpoints : " +pp);
// display matrix
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++)
            {
                System.out.print(matrix[i][j] +"\t");
}
         System.out.println();
    }
}
}
