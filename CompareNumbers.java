import java.util.*;
class CompareNumbers{
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		
		int x,y;
		
		System.out.print("Enter the first number :");
		x=input.nextInt();
		
		System.out.print("Enter the second number :");
		y=input.nextInt();
		if(x>y){System.out.println("First Number is Greater than Second Number");
		}else if(x<y){System.out.println("Second Number is Greater than First Number");
		}else{System.out.println("Both Of Numbers are Equal");
		}
	}
}
