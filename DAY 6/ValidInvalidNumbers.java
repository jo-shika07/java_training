class Main
{
public static void main(String args[])
{         
int invalid=0,valid=0,num;
for(int i=0;i<args.length;i++)
{
try
{
num=Integer.parseInt(args[i]);
valid++;
}
catch(Exception ex)
{
invalid++;
continue;
}
}
System.out.println("Valid Numbers : " + valid);
System.out.println("Invalid Numbers : " + invalid);
}}  