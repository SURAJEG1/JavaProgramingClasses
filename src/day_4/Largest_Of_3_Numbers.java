package day_4;

// Condition 
// a>b  && a>c -- a is largest
// b>a  && b>c -- b is largest
// c>a  && c>b -- c is largest

public class Largest_Of_3_Numbers {

	public static void main(String[] args) 
	{
		
		int a=10, b=20, c=30;
		
		if(a>b && a>c)
		{
			System.out.println("a is largest number"+a);
		}
		
		else if(b>a && b>c)
		{
			System.out.println("b is largest number"+b);
		}
	
		else 
		{
			System.out.println("c is largest number"+c);
		}

	}

}
