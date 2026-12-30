class Main
{
public static void main(String args[])
{  
try
{
	int age=125;
	if(age>=120)
	{
	throw new Exception("Invalid Ageeeee ...");
	}
	else
	{
	System.out.println("Valid Age");
	}
}
catch(Exception ex)
{
	System.out.println(ex.getMessage());
}
}} 