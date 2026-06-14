package arrays;

import java.util.Arrays;

public class EvenOddArray {
	public static void main(String[] args) {
		int[] a = { 44, 22, 66, 11, 55, 33 ,44};
		int evenCnt = 0;
		int oddCnt = 0;

		for (int i = 0; i < a.length; i++) {
			if (a[i] % 2 == 0)
				evenCnt++;
			else
				oddCnt++;
		}
		int[] evenArr = new int[evenCnt];
		int[] oddArr = new int[oddCnt];
		
		int evenIndex=0;
		int oddIndex=0;
		
		for (int i = 0; i < a.length; i++) {
			if(a[i]%2==0)
			{
				evenArr[evenIndex]=a[i];
				evenIndex++;
			}
			else {
				oddArr[oddIndex]=a[i];
				oddIndex++;
			}
		}
		System.out.println("Array of Even elements:"+Arrays.toString(evenArr));
		System.out.println("Array of odd elements:"+Arrays.toString(oddArr));
		
	}
}