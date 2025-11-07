package pack2;

public class Test 
{
	public static void main(String[] args)
	{
		char [] charArray = "Mihir@123".toCharArray();
		UserCredentials userCred=new UserCredentials(charArray);
		System.out.println("Password: "+userCred);
		System.out.println(charArray);
	}
}
