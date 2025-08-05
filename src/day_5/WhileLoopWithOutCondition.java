package day_5;

public class WhileLoopWithOutCondition {

	public static void main(String[] args) {
		 int i=1;
		 
		 while(i<=10)// if i put(true)in while loop infinite look is happen. 
		 {
			 System.out.println("Helo");
			 i++;
			 if(i==10) // if i put condition in (if) and (break) after the jump the loop
			 {
				 break;
			 }
		 }

	}

}
