package Data_Structure;
import java.util.*;

public class Selection {
		static void insert(int arr[]) {
			for(int i=0; i<arr.length-1; i++) {
				int min=i;
				for(int j=i+1; j<arr.length; j++) {
					if(arr[j]<arr[min]) {
						min=j;
					}
				}
				int temp=arr[i];
				arr[i]=arr[min];
				arr[min]=temp;
			}

				
			}
		

	public static void main(StringExample[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter thr number of Array");
		
		int num= sc.nextInt();
		int arr[]=new int[num];
		
		System.out.println("Enter the Array");
		for(int i=0;i< arr.length; i++) {
			arr[i]=sc.nextInt();
			
		}
		insert(arr);
		for(int i=0; i<arr.length;i++) 
			System.out.print(arr[i] +"  ");
		
		

	}

	}



