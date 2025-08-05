package com.code;

public class BinarySearch {
	public static void main(String[] args) {
		int[] arr = { 11, 23, 31, 45, 59 }; // Must be sorted
		int key = 31;
		int low = 0, high = arr.length - 1;
		boolean found = false;

		while (low <= high) {
			int mid = (low + high) / 2;

			if (arr[mid] == key) {
				System.out.println("Binary Search: Element found at index " + mid);
				found = true;
				break;
			} else if (arr[mid] < key) {
				low = mid + 1;
			} else {
				high = mid - 1;
			}
		}

		if (!found) {
			System.out.println("Binary Search: Element not found");
		}
	}
}
