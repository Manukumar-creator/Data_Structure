package Data_Structure;

public class count_digit {

	public static void main(String[] args) {
		int num  =678912;
		int count =0;
		
		while(num > 0) {
			num=num/10;
			count++;
			
		}
		System.out.println("count the nummber :" + count  );

	}

}
