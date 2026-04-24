package lab2;

import java.util.Scanner;

public class laboratory {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner input = new Scanner(System.in);

int radius;
double length;

System.out.print("Geriin radius: "); 
radius = input.nextInt();

length = radius*3.14*2*3; 

System.out.printf("Busnii urt " + length); 

input.close();
}
}
