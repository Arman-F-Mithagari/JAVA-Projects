// Multiple Inheritance using Interfaces in Java

interface Vehicle 
	{
    		void start();   // abstract method
	}

	interface Machine 
	{
    		void stop();    // abstract method
	}
	
	class Car implements Vehicle, Machine 
	{
    	
		@Override
    		public void start() 
		{
		        System.out.println("Car has started.");
    		}

    		@Override
    		
		public void stop() 
		{
        		System.out.println("Car has stopped.");
    		}
	
    		// Additional method
    		
		public void drive() 
		{
       			System.out.println("Car is driving...");
    	}
}

public class MultiInheritance 
{
    public static void main(String[] args) 
	{
        
	// Polymorphism: Vehicle reference
       
	   	Vehicle v = new Car();
         
	   	v.start();
        
	// v.stop(); // Not accessible through Vehicle reference

       	// Polymorphism: Machine reference
        
		Machine m = new Car();
        	m.stop();
        // m.start(); // Not accessible through Machine reference

        // Actual Car reference (can access all methods)
        
		Car c = new Car();
        	c.start();
        	c.drive();
        	c.stop();
    	}
}
