package day_4;

public class Multiple_Statement {

	public static void main(String[] args) 
	{
		//Example 1
		
		/*if(true)
		{
			System.out.println(1);
		}
			
		else
		{
			System.out.println(2);
		}
		*/
			
		//Example 2
		
		/*if(1==2)                       
		{
			System.out.println(1);
		}
		
		else
		{
			System.out.println(2);
		}
		*/
		
		
		//Example 3
		
		if(false)
		{
			if(true)
			{
				System.out.println("abc");
			}
			else
			{
				System.out.println("xyz");
			}
		}
		else 
		{
			System.out.println("123");
		}
	}

}
