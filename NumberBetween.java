import java.util.*;
class NumberBetween {
	public static void main(String args[]){
		Scanner input=new Scanner(System.in);
	System.out.print("Enter a Number : ");
	int x = input.nextInt();
	if(x>10 & x<50){System.out.println("This Number is Between 10 & 50");
	}else{System.out.println("This Number is not Between 10 &50");
	}
	}
}
