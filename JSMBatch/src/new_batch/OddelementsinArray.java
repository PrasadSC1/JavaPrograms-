package new_batch;

public class OddelementsinArray {
	public static void main(String[]args) {
		int arr[]= {11,22,36,42,53,61};
		int a=arr.length;
		for(int i=0;i<a;i++) {
			if(arr[i]%2!=0) {
				System.out.println(arr[i]);
			}
		}
	}

}
