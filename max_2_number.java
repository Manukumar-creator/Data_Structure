package Data_Structure;

public class max_2_number {

	public static void main(String[] args) {
		int arr[] = {19, 9, 4, 5, 6, 90};
		int max_1= arr[0];
		int max_2= arr[0];
		
		for(int i=0; i<arr.length; i++) {
			if(max_1 < arr[i]) {
				max_2 = max_1;
				max_1 = arr[i];
				
			}
	
		}
             System.out.println("max_1: "+ max_1);
        System.out.println("max_2: "+ max_2);

	}

}


