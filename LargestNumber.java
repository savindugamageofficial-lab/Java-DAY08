import java.util.*;
class LargestNumber {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		
		int x,y;
		
		System.out.print("Enter the first number :");
		x=input.nextInt();
		
		System.out.print("Enter the second number :");
		y=input.nextInt();
		if(x>y){System.out.println("First Number is the Largest Number");
		}else{System.out.println("Second Number is the Largest Number");
		}
	}
}
