package Task4;

import java.util.*;

public class QuesFour {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the First Number: ");
		int num1 = input.nextInt();
		System.out.print("Enter the Second Number: ");
		int num2 = input.nextInt();
		int temp = 0;
		System.out.println("Before swapping Number1: "+num1);
		System.out.println("Before swapping Number2: "+num2);
		temp = num1;
		num1 = num2;
		num2 = temp;
		
		System.out.println("After swapping Number1: "+num1);
		System.out.println("After swapping Number2: "+num2);
		
	}

}
/*Output
Enter the First Number: 12
Enter the Second Number: 13
Before swapping Number1: 12
Before swapping Number2: 13
After swapping Number1: 13
After swapping Number2: 12
*/
 
