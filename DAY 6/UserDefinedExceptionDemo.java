// Example of user defined exception
class NGPException extends Exception
{
public NGPException(String msg)
{
super(msg);
}
}
class Main
{
public static void main(String args[])
{  
try
{
	int age=125;
	if(age>=120)
	{
	throw new NGPException("Check vote age ...");
	}
	else
	{
	System.out.println("Valid Age");
	}
}
catch(NGPException ex)
{
	System.out.println(ex.getMessage());
}
}} 