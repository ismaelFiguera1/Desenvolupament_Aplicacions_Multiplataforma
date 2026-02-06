
public class HolaMundo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.print("Hola ");
		for (int i = 0; i < args.length; i++) {
			if (i == args.length -2) {
				System.out.print( args[i] + " i ");
			} else {
				if (i == args.length -1) {
					System.out.print( args[i] + ".");
				} else {
					System.out.print( args[i] + ", ");
				}
				
			}
			
			
		}
		

		
		
	}



}
