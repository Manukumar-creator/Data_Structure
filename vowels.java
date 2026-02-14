package Data_Structure;

public class vowels {

	public static void main(String[] args) {
		String name ="Manukumar";
		int count =0;
		
		name.toLowerCase();
		
		for(int i=0; i<name.length(); i++) {
			char ch =  name.charAt(i);
			
			if( ch=='a' || ch=='e' ||ch=='i' || ch=='o' ||ch=='u'  ) {
				count ++;
			}
			
		}
		System.out.println("vowels are: "+ count);

	}

}
