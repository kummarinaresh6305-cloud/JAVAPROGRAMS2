package Bank_Account;

public class Account1 {
	public static void main(String[] args)
    {
  	  Account ac1 = new Account("76UY8576YTUR86Y",2000.9);
  	  System.out.println(ac1);
  	  Account ac2 = new Account("76UY8576YTUR86Y",2000.9);
  	  System.out.println(ac2);
  	  System.out.println(ac2.getAccountNumber());
  	 System.out.println(ac2.getBalance());
    }
}
