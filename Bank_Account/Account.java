package Bank_Account;

class Account {
          private String AccountNumber;
          private double balance;
          Account(String AccountNumber,double balance)
          {
        	  this.AccountNumber = AccountNumber;
        	  this.balance  = balance;          
          }  
          public String getAccountNumber()
          {
        	  return AccountNumber;
          }
          public double getBalance()
          {
        	  return balance;
          }
}
