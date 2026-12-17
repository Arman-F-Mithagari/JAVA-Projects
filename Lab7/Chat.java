// Multi-threaded Chat Simulation in Java

class ChatUser extends Thread 
{
   	 private String[] messages;
   	 private volatile boolean running = true;
    	 private volatile boolean suspended = false;

   	 public ChatUser(String name, String[] messages, int priority) 
	 {
         
		super(name);
        	this.messages = messages;
        	this.setPriority(priority);
    	}

    	@Override
    	public void run() 
	{
        	for (String msg : messages) 
		{
            		synchronized (this) 
			{
                		while (suspended) 
				{
                    			try 
					{
                        			wait(); // wait until resumed
                    			} 
					catch (InterruptedException e) 
					{
                        			e.printStackTrace();
                    		}
                	}
            	}
		if (!running) break; // if stopped, exit thread

            	System.out.println(getName() + " says: " + msg);

            	try 
		{
                	Thread.sleep(500); // simulate typing delay
            	} 
		catch (InterruptedException e) 
		{
                	e.printStackTrace();
            	}
        }
        System.out.println(getName() + " has finished chatting.");
   }

    // Suspend thread
    	
    public void suspendThread() 
   {
        suspended = true;
   }

   // Resume thread
	
   public synchronized void resumeThread() 
   {
        suspended = false;
        notify();
   }

    // Stop thread
    
	public void stopThread() 
	{
        	running = false;
        	this.interrupt(); // ensure it exits wait/sleep
    	}
}
public class Chat
{
    	public static void main(String[] args) 
    	{
        	String[] user1Msgs = {"Hello!", "How are you?", "I am fine.", "Bye!"};

        	String[] user2Msgs = {"Hi!", "I am good, thanks.", "What about you?", "See you!"};

        	ChatUser user1 = new ChatUser("User1", user1Msgs, 
		Thread.NORM_PRIORITY);

        	ChatUser user2 = new ChatUser("User2", user2Msgs, 
		Thread.MAX_PRIORITY); // higher priority

        	user1.start();
        	user2.start();

        	System.out.println("User1 alive? " + user1.isAlive());
        	System.out.println("User2 alive? " + user2.isAlive());

        	try 
		{
            		Thread.sleep(1000);

            		System.out.println("\n--- Suspending User1 ---\n");
            		user1.suspendThread();

            		Thread.sleep(2000);

            		System.out.println("\n--- Resuming User1 ---\n");
            		user1.resumeThread();

            		Thread.sleep(1500);

            		System.out.println("\n--- Stopping User2 ---\n");
            		user2.stopThread();

            		// Synchronize with join

            		user1.join();
           		user2.join();
        	} 
		catch (InterruptedException e) 
		{
            		e.printStackTrace();
        	}

        	System.out.println("User1 alive? " + user1.isAlive());
        	System.out.println("User2 alive? " + user2.isAlive());
        	System.out.println("Chat session ended.");
    	}
}