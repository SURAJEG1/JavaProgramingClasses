package day_3;

public class Decrement_Operator {

	public static void main(String[] args) 
	{
		//Case 1
		
		/*int a=10;
		 
		//a=a-1;
		a--;
		System.out.println(a);
		*/
		
		//Case 2
		/*int a=10;
		 
		int res=a--;             // post decrement operator
		System.out.println(res); //10
		System.out.println(a);   //9 
		*/
		
		//Case 3
		
		int a=10;
		
		int res=--a;              // pre decrement operator 
		System.out.println(res);  //9
		System.out.println(a);    //9

	}

}
