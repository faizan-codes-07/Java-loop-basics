public class loopMain
{
	public static void main(String[] args) {
	  // print gemini 4 time 
	
		System.out.println("gemini");
		System.out.println("gemini");
		System.out.println("gemini");
		System.out.println("gemini");
		
		// but in loop
		
		for (int i = 0; i <= 4; i++ ) {
		   System.out.println("gemini");
		   
		   // print gemini 100 time (loop) 
		   // Since I previously declared it as i, I am now naming it x. They cannot share the same name
		  
		   for (int x = 0; x < 100; x++) {
		       System.out.println("gemini");
		   }
		   
		   
		}
	}
}
