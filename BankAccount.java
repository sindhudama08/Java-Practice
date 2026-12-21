class BankAccount {
	String customerName;
	long accNumber;
	long mobileNumber;
	String accType;
	double currentBalance;
	double deposit;
	double withDraw;
	static String branchName = "KVB";
	static long ifscCode = 35688389L;
	static long bankHelplineNo = 9073367567L;
	void createAccount(String c, long m,String t,double b) {
		customerName = c;
		mobileNumber = m;
		accType = t;
		currentBalance = b;
	}
	void deposit(double d) {
		currentBalance = currentBalance + d;
		sendCreditAlert();
		System.out.println("Current balance:" +currentBalance);
	}
        private void sendCreditAlert() {
		System.out.println("Alert:Your Amount is credited successfully");
	} 
	void withDraw(double w) {
         currentBalance = currentBalance - w;
		 sendDebitAlert();
		 System.out.println("Current balance:" +currentBalance);
	}
         private void sendDebitAlert() {
		 System.out.println("Alert:Amoubnt is debited from your account");
		 }
    void checkBalance() {
	    System.out.println("Current Balance:" +currentBalance);
   }
   void displayCustomerDetails() {
     System.out.println("Customer Name:     \t" +customerName);
	 System.out.println("Mobile Number:     \t" +mobileNumber);
	 System.out.println("Account Type:      \t" +accType);
	 System.out.println("Current Balance:   \t" +currentBalance);
	}
	void displayBankDetails() {
       System.out.println("Branch Name:           \t" +branchName);
	   System.out.println("IFSC Code:             \t" +ifscCode);
	   System.out.println("Bank Helpline Number:  \t" +bankHelplineNo);
	}
	
	public static void main(String[] args) {
        System.out.println(BankAccount.branchName);
		System.out.println(BankAccount.ifscCode);
		System.out.println(bankHelplineNo);
		BankAccount obj = new BankAccount();
		obj.displayBankDetails();
		obj.createAccount("Mahesh", 9392722588L, "savings", 20000.0);
		obj.displayCustomerDetails();
		obj.deposit(50000.0);
		obj.withDraw(2000.0);
		
	}
}
