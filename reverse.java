package Data_Structure;
import java.util.*;

public class reverse {
	static void reverse(int arr[]) {
		 int i=0, j=arr.length-1;
		   while(i< j) {
			   int temp =arr[i];
			   arr[i]=arr[j];
			   arr[j]=temp;
			   i++; j--;
		   }
		   System.out.println(" array"+ Arrays.toString(arr));
	}


	public static void main(StringExample[] args) {
	   int [] arr= {45 ,6, 65, 35};
	   reverse(arr);
	  
		   
	   }
}

	


