import java.util.*;
class TemperatureCheck {
	public static void main(String args[]){	
		Scanner input = new Scanner(System.in);
		int t;
		System.out.print("Enter The Temperature in Celcius : ");
		t=input.nextInt();
		
		if(t>30){System.out.println("It is Hot");
		}else{System.out.println("It is not Hot");
		}
		
	}
}
