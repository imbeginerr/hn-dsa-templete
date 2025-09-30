package vn.hn;

public class Stack {
	private int[] arr = new int[10];
	int size;
	int top;
	public Stack(){
		size = arr.length;
		top = -1;
	}
	public void push(int data)
	{
		if (top < size -1)
			arr[++top] = data;
		else System.out.println("Stack Overflow");
	}
	
	public int pop(){
		if (top >= 0)
			return arr[top--];
		else {
			System.out.println("Stack Underflow");
			return -1;
		}
	}
	
	public int peek(){
		if (top >= 0)
			return arr[top];
		else {
			System.out.println("Stack Underflow");
			return -1;
		}
	}
	public void printStack(){
		for(int n : arr){
			System.out.println(n + "");
		}
		System.out.println();
	}
}
