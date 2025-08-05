package day_6;

// Declare an array.
// add value into array.
// find length of an array.
// read single value from an array.
// read multiple values from an array.


public class SingleDimensionalArray {

	public static void main(String[] args) {
		// declaring array.
		
		// Approach1
		
		/*int a[]=new int[5];
		
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
		*/
		
		// Approach 2
		
		int b[]= {100,200,300,400,500};
		
		// find length of an array.
		
		System.out.println("length of an array:"+b.length);
		
		
		//read single from an array.
		
		System.out.println(b[3]);  //here 3 is index
		
		//normal for loop
		
		/*for(int i=0; i<b.length;i++)  // i<=4   i<5   i<=b.length-1  i<b.length
		{
			System.out.println(b[i]); 
		}
		*/
		
		// enhanced for loop / for..each loop
		
		for(int x:b)
		{
			System.out.println(x);
		}
		
		

	}

}
