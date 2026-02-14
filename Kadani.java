package Data_Structure;
import java.util.*;

public class Kadani {
	static void subsum(int arr[]) {
		int current=arr[0];
		int maxsum=arr[0];
		for(int i=0; i<arr.length; i++) {
			current=Math.max(arr[i],  current + arr[i]);
			maxsum=Math.max(current, maxsum);
			
		}
		System.out.println("Sub Array sum :"+ maxsum);
	}


	public static void main(StringExample[] args) {
		int arr[] = {-2,1,-3,4};
		Kadani.subsum(arr);
	
		

}
}
