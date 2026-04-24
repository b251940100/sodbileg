package lab2;
	import java.util.Scanner;

	  public class lab2 {
	  public static void main(String[] args) {
	  
	    Scanner input = new Scanner(System.in);
	    
	    double number1, number2, arithmetic, geometry, sum;
	   
	    System.out.print("Ehnii too: "); 
	    number1 = input.nextInt();
	    
	    System.out.print("hoyr doh too: "); 
	    number2 = input.nextInt();
	    
	    sum = number1 + number2;
	    
        arithmetic = sum/2;
	    
	    System.out.printf("arithmetic dundaj ni " + arithmetic + "\n");
	    
	    geometry = Math.sqrt(number1*number2);
	    
	    System.out.printf("geometry dundaj ni " + geometry);
	   
	    input.close();   
	  }
	}
	
