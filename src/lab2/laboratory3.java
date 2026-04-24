package lab2;
	import java.util.Scanner;

	public class laboratory3 {
	  public static void main(String[] args) {
	  
	    Scanner input = new Scanner(System.in);
	    
	    int aY, aX, bY, bX, cX, cY, area;
	    
	    System.out.print("ehnii ugsun tseg: "); 
	    aY = input.nextInt();
	    aX = input.nextInt();
	    
	    System.out.print("hoyrdoh tseg: "); 
	    bY = input.nextInt();
	    bX = input.nextInt();
	    
	    System.out.print("guravdah tseg: "); 
	    cY = input.nextInt();
	    cX = input.nextInt();
	    
	    area = ((aX * (bY - cY) + bX * (cY - aY) + cX * (aY - bY)))/2;
	    
	    System.out.printf("area is %d", area); 
	    
	    input.close();
	    
	  }
	}
