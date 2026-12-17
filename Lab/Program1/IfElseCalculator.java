import java.util.Scanner;

public class IfElseCalculator 
{
    public static void main(String[] args) 
	{
        	Scanner scanner = new Scanner(System.in);
        	boolean continueCalc = true;

        	System.out.println("=== Java Calculator Using If-Else ===");

        	while (continueCalc) 
		{
            		// Input numbers
            		System.out.print("Enter first number: ");
            		double num1 = scanner.nextDouble();

            		System.out.print("Enter second number: ");
            		double num2 = scanner.nextDouble();

            		// Input operation
            		System.out.print("Choose operation (+, -, *, /, %): ");
            		char operator = scanner.next().charAt(0);

            		double result;

            		// Perform operation using if-else
            		if (operator == '+') 
		{
                		result = num1 + num2;
                		System.out.println("Result: " + result);
            		} 
			else if (operator == '-') 
			{
                		result = num1 - num2;
                		System.out.println("Result: " + result);
            		} 
			else if (operator == '*') 
			{
                		result = num1 * num2;
                		System.out.println("Result: " + result);
            		} 
			else if (operator == '/') 
			{
                		if (num2 != 0) {
                    		result = num1 / num2;
                    		System.out.println("Result: " + result);
                	} 
			else 
			{
                    		System.out.println("Error: Cannot divide by zero.");
                	}
            	} 
		else if (operator == '%') 
		{
                	if (num2 != 0) 
			{
                    		result = num1 % num2;
                    		System.out.println("Result: " + result);
                	} 
			else 
			{
                    		System.out.println("Error: Cannot perform modulus by zero.");
                	}
              } 
	       else 
		{
                	System.out.println("Invalid operator. Please use +,-, *, /, or %.");
            	}

            	// Ask user to continue
					System.out.print("Do you want to perform another calculation? (Y/N): ");
               char choice = scanner.next().charAt(0);
               
		if (choice == 'N' || choice == 'n') 
		{
                	continueCalc = false;
                	System.out.println("Calculator closed. Goodbye!");
          	}
     	}

     	scanner.close();
    }
}




