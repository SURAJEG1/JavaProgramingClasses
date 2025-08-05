package day_5;

public class Whileloop_Demo {

	public static void main(String[] args) {
		
		//Example-1: Print 1.... to 10 number.
		
		/*int i=1;     // Initilization 
		
		while(i<=10)  // Condition 
		{
			System.out.println(i);
			i++;                   // Incrementation
			 	
		}
		*/
		
		//Example-2 Print Hello message 10 times.
		
		/*int i=1;
		
		while(i<=10)
		{
			System.out.println("Hello");
			i++;
			
		}*/
		
		
	    //Example-3 Print Even number between 1 to 10.
	
		/*int i=2;
		
		while(i<=10)
		{
			System.out.println(i);
			i+=2;      // i=i+2
					
		}
		*/
	
	
		//Approach-2 
		
		/*int i=1;
		
		while(i<=10)
		{
			if(i%2==0)
			{
			System.out.println(i);
			}
			i++;
		}*/
		
		//Example-4 print 1........10.
		/*1 Odd
		2 Even
		3 Odd
		4 Even
		5 Odd
		.
		.
		.
		10 Even*/
		
		/*int i=1;
		
		while(i<=10)
		{
			if(i%2==0)
			{
			System.out.println(i + "Even");
			}
			else
			{
				System.out.println(i + "Odd");
			}
			i++;
		}*/
		
		// Exampe-5 Print 10....... 1 numbers in desending order.
		int i=10;
		
		while(i>=0)
		{
			System.out.println(i);
			i--;
		}
	
	}

}
