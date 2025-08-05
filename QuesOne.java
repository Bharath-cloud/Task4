package Task4;

import java.util.Scanner;

public class QuesOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a,b,c,d;
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of a");
		a = sc.nextInt();
		System.out.println("Enter the value of b");
		b = sc.nextInt();
		System.out.println("Enter the value of c");
		c = sc.nextInt();
		System.out.println("Enter the value of d");
		d = sc.nextInt();
		
		if ((a+b)>(c+d)) System.out.println("The sum of a and b is greater than sum of c and d");
		else if((a+b)<(c+d)) System.out.println("The sum of a and b is lesser than sum of c and d");
		else System.out.println("The sum of a and b is equal to sum of c and d");

	}

}
//OUTPUT
/*Enter the value of a
100
Enter the value of b
200
Enter the value of c
50
Enter the value of d
40
The sum of a and b is greater than sum of c and d*/