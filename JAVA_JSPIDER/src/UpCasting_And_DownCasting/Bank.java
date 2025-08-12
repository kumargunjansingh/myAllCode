package UpCasting_And_DownCasting;

class StateBankOfIndia {
	
	void bankHeadOffice() {
		System.out.println("State Bank of India Head Office  = Mumbai");
	}
}

class StateBankOfMysore extends StateBankOfIndia {
	
	@Override
	void bankHeadOffice() {
		System.out.println("State Bank of Mysore Head Office  = Mysore");
	}
}

class StateBankOfPatiala extends StateBankOfIndia {
	
	@Override
	void bankHeadOffice() {
		System.out.println("State Bank of Patiala Head Office  = Patiala");
	}
}


public class Bank {
	
	void printMethod(StateBankOfIndia obj) {
		obj.bankHeadOffice();
	}
	
	public static void main(String[] args) {
		Bank obj = new Bank();
		
		StateBankOfIndia sbiObj = new StateBankOfPatiala();  // UpCasting
		
		obj.printMethod(sbiObj);  
	}

	

}
