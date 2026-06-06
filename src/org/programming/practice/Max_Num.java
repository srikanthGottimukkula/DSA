package org.programming.practice;

public class Max_Num {

	public static void main(String[] args) {

		int n = 5;
		int ar[] = { -2, -7, -1, -10, -16 };

		int max = maxNum(ar, n);
		System.out.println(max);
	}

	private static int maxNum(int[] ar, int n) {
		int max = ar[0];//ar[n-1], Integer.MIN
		for (int i = 1; i < n; i++) {
			if (max < ar[i]) {
				max = ar[i];  //-2<-7 false -10  -9  -8  -7  -6  -5  -4  -3  -2  -1   0
			}
		}
		return max;
	}

}
