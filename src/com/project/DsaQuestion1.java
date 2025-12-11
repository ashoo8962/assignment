package com.project;

public class DsaQuestion1 {
    public static int maxSubArrayOfSizeK(int[] arr, int k) {
        int windowSum = 0;
        int maxSum = 0;

        // First window
        for (int i = 0; i < k; i++) {
            windowSum += arr[i];
        }
        maxSum = windowSum;

        // Slide the window
        for (int end = k; end < arr.length; end++) {
            windowSum += arr[end] - arr[end - k];  // Add new element, remove old
            maxSum = Math.max(maxSum, windowSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] arr = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSubArrayOfSizeK(arr, k));  // Output: 9
    }
}
