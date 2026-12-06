import java.util.*;
class BankBalanceCheck {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		int bal;
		System.out.println("Enter your Bank Balance : ");
		bal=input.nextInt();
		if(bal>=5500){System.out.println("Withdrawal Successful");
		}else{System.out.println("Withdrawal Unsuccessful");
		}
	}
}
