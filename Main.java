import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
	    
	    final int value = 9;
	    
	    
	    Scanner input = new Scanner(System.in);
	   
	    
	     System.out.println("Guess the secret number (between 1 and 100):");
        int guessvalue = input.nextInt();
	    while(guessvalue!=value){
	   
	   System.out.println("Try again!");    
	   guessvalue = input.nextInt();
	        
	    }
	        System.out.println("Correct!"+value);
	    
	    
	    
		
	}
}
