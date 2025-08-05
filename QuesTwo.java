package Task4;

import java.util.Scanner;

public class QuesTwo {
public static void main(String[] args) {
	System.out.println("Enter a number:");
	Scanner input = new Scanner (System.in);
	int num = input.nextInt();
	if (num%2 == 0) {
		System.out.println("Given number is Even");
	}else System.out.println("Given number is odd");
	
}
}

//Output
/*Enter a number:
122
Given number is Even
*/