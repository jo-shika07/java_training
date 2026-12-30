class Main
{
static int meth()
{
try
{
return 1;
}
catch(Exception ex)
{
return 2;
}
finally
{
return 3;
}
}
public static void main(String args[])
{  
int ans=meth();
System.out.println(ans);
}  
 }