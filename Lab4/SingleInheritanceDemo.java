// Superclass
class Animal 
{
    void eat() 
    {
        System.out.println("This animal eats food.");
    }

    void sleep() 
    {
        System.out.println("This animal sleeps peacefully.");
    }
}

// Subclass
class Dog extends Animal 
{
    void bark()
    {
        System.out.println("The dog barks loudly.");
    }
}

// Main class
public class SingleInheritanceDemo
 {
    public static void main(String[] args) 
	{
        	Dog myDog = new Dog();

        	// Calling methods from superclass
        	myDog.eat();
        	myDog.sleep();

        	// Calling method from subclass
        	myDog.bark();
    	}
}
