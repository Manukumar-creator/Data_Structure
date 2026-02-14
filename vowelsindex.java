package Data_Structure;

public class vowelsindex {

	public static void main(String[] args) {
		String name ="Manukumar";
		
		
		name.toLowerCase();
		
		for(int i=0; i<name.length(); i++) {
			char ch =  name.charAt(i);
			
			if( ch=='a' || ch=='e' ||ch=='i' || ch=='o' ||ch=='u'  ) {
				System.out.println("vowels are: "+ ch + "in index "+ i);
				
			}
			
		}
		

	}

}
