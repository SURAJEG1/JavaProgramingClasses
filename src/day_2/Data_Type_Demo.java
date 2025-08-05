package day_2;

public class Data_Type_Demo 
{

	public static void main(String[] args) {
		//Numeric data types
		int a=100, b=200;
		System.out.println("the value of a is:"+a);
		System.out.println("the value of b is:"+b);
		System.out.println(a+b);
		System.out.println("the sum of a and b is:"+a+b);
		System.out.println("the sum of a and b is:"+(a+b));
		
		//Example: output- 
		/*the value of a is:100
		the value of b is:200
		300
		the sum of a and b is:100200
		the sum of a and b is:300
		*/
		
		
		byte by=125;
		System.out.println(by);
		
		short sh=3525;
		System.out.println(sh);
		
		long lg=12312343211L;       //literal is needed (L/l).
		System.out.println(lg);
		
		
		//Decimal Number
		
		float item_price=12.5F;    // literal is needed (F/f). 
		System.out.println(item_price);
		
		double dbl=1234.10032;
		System.out.println(dbl);
		
		
		char grade='A';
		System.out.println(grade);
		
		String name="Shiva";
		System.out.println(name);
		
		/*
		char ch='ABC';     //Invalid
		String ch='ABC';   //Invalid
		String ch='A';     //Invalid
		String ch="A";     //Valid   
		*/
		
		
		//Boolean value allows only (true & false)
		
		boolean tr=true;
		boolean fl=false;
		System.out.println(tr);
		System.out.println(fl);
		
		//boolean t="true";   //Not Valid
		//boolean f="false";  //Not Vaild
		//String bl=true;     //Not Valid
		//String bl="true";   //Vaild
	
		
		
		

	}

}
