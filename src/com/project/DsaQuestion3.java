package com.project;
import java.util.*;

public class DsaQuestion3 {
	
	public class TopKFrequent {
	    public static int[] topKFrequent(int[] nums, int k) {
	        // Step 1: Count frequency of each number
	        Map<Integer, Integer> freqMap = new HashMap<>();
	        for (int num : nums) {
	            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
	        }

	        // Step 2: Min-heap storing entries based on frequency
	        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
	            new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

	        // Step 3: Keep only top k elements in heap
	        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
	            minHeap.add(entry);
	            if (minHeap.size() > k) {
	                minHeap.poll();
	            }
	        }

	        // Step 4: Extract elements from heap
	        int[] result = new int[k];
	        int i = 0;
	        while (!minHeap.isEmpty()) {
	            result[i++] = minHeap.poll().getKey();
	        }

	        return result;
	    }

	    public static void main(String[] args) {
	        int[] nums = {1, 1, 1, 2, 2, 3};
	        int k = 2;
	        System.out.println(Arrays.toString(topKFrequent(nums, k))); // [1, 2]
	    }
	}}
