package Task4;
import java.util.*;

public class QuesFive {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		System.out.print("Enter a number: ");
		int num = input.nextInt();
		int count = 0;
		for(int i =2; i<=num-1; i++) {
			if(num%i==0) {
				count++;
			
			}
		}
		if(count==0)System.out.println("It is a prime number");
		else System.out.println("Not a prime number");
		
	}

}
/*Output
Enter a number: 53
It is a prime number
*/