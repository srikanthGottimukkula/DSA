package org.programming.practice;

public class UnquieNum {

	public static void main(String[] args) {

		int n = 9;
		int[] ar = { 1, 9, 2, 3, 1, 3, 9, 8, 20 };
		uniNum(ar, n);

	}

	private static void uniNum(int[] ar, int n) {
		for (int i = 0; i < n; i++) {
			int freq = 0;
			for (int j = 0; j < n; j++) {
				if (ar[i] == ar[j]) {
					freq++;
				}
			}
			if (freq == 1) {
				System.out.print(ar[i] + " ");
			}
		}

	}

}
