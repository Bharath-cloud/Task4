package Task4;

import java.util.Scanner;

public class QuesTen {

	public static void main(String[] args) {
		   Scanner input = new Scanner(System.in);
		   System.out.println("Enter a Integer value: ");
		   int num= input.nextInt();
		   int count=0;
		   
		   while(num>0) {
			   num=num/10;
			   count++;
		   }
		   System.out.println("Number of Digits in Integer is "+count);
	}

}

/*Output
Enter a Integer value: 
78532782
Number of Digits in Integer is 8
 */