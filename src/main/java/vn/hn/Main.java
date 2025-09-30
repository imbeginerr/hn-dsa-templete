package vn.hn;

public class Main {
	public static void main(String[] args) {
		Main m = new Main();
		m.sort();
	}
	
	private void sort() {
		int[] nums = {6 ,5,7,3,8,2};
//		int size = nums.length;
//		int temp = 0;
//		int minIndex = -1;
//		bubbleSort(nums, size, temp);
//		selectionSort(nums, size, temp, minIndex);
//		insertionSort(nums, size);
//		quickSort(nums, 0, nums.length -1);
		mergeSort(nums, 0, nums.length -1);
		System.out.println("\nAfter sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
	}
	
	public void mergeSort(int[] nums, int low, int hight) {
		if (low < hight){
			int mid = (low + hight) / 2;
			mergeSort(nums, low, mid);
			mergeSort(nums, mid + 1, hight);
			merge(nums, low, mid,  hight);
		}
	}
	
	public void merge(int[] nums, int low, int mid, int hight) {
		int n1 = mid - low + 1;
		int n2 = hight - mid;
		
		int[] lNums = new int[n1];
		int[] rNums = new int[n2];
		
		for (int i = 0; i < n1; i++){
			lNums[i] = nums[low + i];
		}
		for (int j = 0; j < n2; j++){
			rNums[j] = nums[mid + 1 + j];
		}
		
		int i = 0;
		int j = 0;
		int k = low;
		
		while (i < n1 && j < n2){
			if (lNums[i] <= rNums[j]){
				nums[k] = lNums[i];
				i++;
			} else {
				nums[k] = rNums[j];
				j++;
			}
			k++;
		}
		
		while (i < n1){
			nums[k] = lNums[i];
			i++;
			k++;
		}
		
		while (j < n2){
			nums[k] = rNums[j];
			j++;
			k++;
		}
	}
	
	public 	int partition(int[] nums, int low, int hight){
		int pivot = nums[hight];
		int i = low - 1;
		
		for (int j = low; j < hight; j++){
			if (nums[j] < pivot){
				i++;
				int temp = nums[i];
				nums[i] = nums[j];
				nums[j] = temp;
			}
		}
		int temp = nums[i+1];
		nums[i+1] = nums[hight];
		nums[hight] = temp;
		return i+1;
	}
	public void quickSort(int[] nums, int low, int hight) {
		if (low < hight) {
			int pi = partition(nums, low, hight);
			
			quickSort(nums, low, pi-1);
			quickSort(nums, pi + 1, hight);
			
		}
		
		System.out.println("\nAfter sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
	}
	

	public void insertionSort(int[] nums, int size) {
		System.out.println("Before sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
		
		for (int i = 1; i < size; i++){
			int j = i -1;
			int key = nums[i];
			while (j >= 0 && nums[j] > key){
				nums[j+1] = nums[j];
				j--;
			}
			nums[j + 1] = key;
		}
		
		System.out.println("\nAfter sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
	}
	
	public void selectionSort(int[] nums, int size, int temp,  int minIndex) {
		System.out.println("Before sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
		
		for (int i = 0; i < size - 1; i++){
				minIndex = i;
			for (int j = i + 1; j < size; j++){
				if (nums[minIndex] > nums[j])
					minIndex = j;
			}
				temp = nums[minIndex];
				nums[minIndex] = nums[i];
				nums[i] = temp;
			System.out.print( "\n");
			for (int num : nums){
				System.out.print(num + " ");
			}
		}
		
		
		System.out.println("\nAfter sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
	}
	
	public void bubbleSort(int[] nums, int size, int temp) {
		System.out.println("Before sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
		
		for (int i = 0; i < size - 1; i++){
			for (int j = 0; j < size - i - 1; j++){
				if (nums[j] > nums[j + 1]){
					temp = nums[j];
					nums[j] = nums[j + 1];
					nums[j + 1] = temp;
				}
			}
		}
		
		System.out.println("\nAfter sorting");
		for (int num : nums){
			System.out.print(num + " ");
		}
	}
	private void search() {
		int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		
		int target = 7;
		
		int result = binarySearch(nums, target);
		int result1 = linearSearch(nums, target);
		if (result != -1) {
			System.out.println("Element found at index: " + result + result1);
		} else {
			System.out.println("Element not found");
		}
	}
	public static int linearSearch(int[] nums, int target) {
		int step = 0;
		for (int i = 0; i < nums.length; i++){
			step++;
			if (nums[i] == target) {
				System.out.println("Step taken by Linear: " + step);
				return i;
			}
		}
		
		return -1;
	}
	
	public static int binarySearch(int[] nums, int target) {
		
		int step = 0;
		int left = 0;
		int right = nums.length - 1;
		
		
		while (left <= right) {
			step++;
			int mid = (left + right) / 2;
			
			if (nums[mid] == target) {
				System.out.println("Step taken by Binary: " + step);
				return mid;
			}
			if (nums[mid] < target)
				left = mid + 1;
			
			else
				right = mid - 1;
		}
		
		return -1;
	}

}