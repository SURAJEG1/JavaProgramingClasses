package day_3;

public class Operators_Demo {

	public static void main(String[] args) 
	{
	       //1) Arithmetic operators (+ - * / %) 	

		int a=20, b=10;
		
		int result=a+b; // second type to use 
		
		System.out.println("sum of a and b is:"+(a+b));
		System.out.println("Sum of a and b is:"+(result));
		
		System.out.println("Diff of a and b is:"+(a-b));
		System.out.println("Multiplication of a and b is:"+(a*b));
		System.out.println("Division of a and b is:"+(a/b));
		System.out.println("Modulo Division of a and b is:"+(a%b));
		
		
		  //2) Relational/Comparison operators (> >= < <= != ==)
          // Return boolean value  - True/False
		
		System.out.println(a>b); //true
		System.out.println(a<b); //false
		
		System.out.println(a>=b); //true
		System.out.println(a<=b); //false
		
		b=20;
		System.out.println(a<=b); //true
		System.out.println(a>=b); //true
		System.out.println(a!=b); //false
		System.out.println(a==b); //true
		
		boolean res=a>b;
		System.out.println(res);
		
		  
		  //3) Logical Operator (&&  ! )
		  // Return boolean value - true/false
          // work between 2 boolean value.
		
		boolean x=true;
		boolean y=false;
		System.out.println(x&&y);
		System.out.println(!x);
		System.out.println(!y);
		
		
		boolean b1=10>20;
		System.out.println(b1);  //false
		
		boolean b2=10<20;
		System.out.println(b2);  //true
		
		System.out.println(b1 && b2); //false
		System.out.println(b1);
		
		System.out.println((10<20) && (20>10));  //true
		
		
				
		 
		
	}

}
