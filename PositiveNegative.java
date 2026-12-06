import java.util.*;
class PositiveNegative {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		int num;
		System.out.print("Enter a Number : ");
		num=input.nextInt();
		
		if(num>0){System.out.println("Possitive Number");
		}else if(num<0){System.out.println("Negative Number");
		}else{System.out.println("Zero");
		}
	}
}
