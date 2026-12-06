import java.util.*;
class AgeCheck {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		int age;
		System.out.print("How Old Are You ? : ");
		age=input.nextInt();
		
		if(age>=18){System.out.println("You can Vote");
		}else{System.out.println("You can't Vote");
		}
	}
}
