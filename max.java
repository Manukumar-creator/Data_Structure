package Data_Structure;

public class max {
	
	    static void minmax(int arr[]) {
		int max=arr[0],min=arr[0];
		for(int num: arr) {
			if(max < num)  max=num;
			if(min > num)  min=num;
		}
		System.out.println(max);
		System.out.println(min);
	}

	public static void main(StringExample[] args) {
		int arr[]= {10, 45, 67, 3};
		minmax(arr);
		
		
		
		
		

	}

}
