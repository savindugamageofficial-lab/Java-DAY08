import java.util.*;
class PasswordCheck {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		int p;
		System.out.print("Enter The Password to Login : ");
		p=input.nextInt();
		
		if(p==1234){System.out.println("Login Successful");
		}else{System.out.println("Login Unsuccessful");
		}
		
	}
}
