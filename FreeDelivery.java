import java.util.*;
class FreeDelivery {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		int a;
		System.out.print("Enter your Order Amount : ");
		a=input.nextInt();
		
		if(a>=5000){System.out.println("Delivery Free");
		}else{System.out.println("Delivery Charge : Rs.400");
		}
		
	}
}
