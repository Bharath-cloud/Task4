package Task4;

import java.util.Scanner;

public class QuesNine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age = sc.nextInt();
		if(age>=60) System.out.println("you are a Senior citizen");
		else System.out.println("you are not a Senior citizen");
	}

}

/*Output
Enter your age: 
60
you are a Senior citizen
 */