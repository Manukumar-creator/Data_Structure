package Data_Structure;

public class Sort {

	public static void main(String[] args) {
		int arr[] = {19,9, 4, 5, 6,90};
	
		    // Sorting array only odd index without third variable 
			for(int i=1; i<arr.length; i+=2) {
				for(int j=1; j<arr.length-2; j+=2) {
					if(arr[j] > arr[j+2]) {
						arr[j]=arr[j] +arr[j+2];
						arr[j+2]=arr[j]-arr[j+2];
						arr[j]=arr[j] - arr[j+2];
					}
				}

	}
			for(int i=0; i<arr.length; i++) {
				System.out.print(arr[i] +" ");
			}

			}}
