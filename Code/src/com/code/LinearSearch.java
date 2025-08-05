package com.code;

public class LinearSearch {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = { 15, 22, 38, 49, 57 };
		int key = 49;
		boolean found = false;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				System.out.println("Linear Search: Element found at index " + i);
				found = true;
				break;
			}
		}

		if (!found) {
			System.out.println("Linear Search: Element not found");
		}
	}
}
