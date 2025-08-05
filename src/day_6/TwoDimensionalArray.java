package day_6;

//Declare an array.
//add value into array.
//find length of an array.
//read single value from an array.
//read multiple values from an array.

public class TwoDimensionalArray {

	public static void main(String[] args) {
		
		// Declare an array
		
		// Approach1
		/*int a[][]=new int[3][2];
		
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600;
		*/
		
		//

		int a[][]= { {100,200}, 
				     {300,400}, 
				     {500,600}
				   };
		
		// Find size of array
		System.out.println("length of row"+a.length);
		
		
		 int [][]b= { {10,20},
				      {30,40},
				      {50,60} 
				      }; 
		 System.out.println("length of columns:"+b[0].length);
		 System.out.println("length of row"+b.length);
		 
		 // Read single value from an array
		 //System.out.println(b[2][1]);
		 
		 //  Normal for loop
		 
	
		
		
	

	}

}
