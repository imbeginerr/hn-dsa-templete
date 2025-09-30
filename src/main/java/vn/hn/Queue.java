package vn.hn;

public class Queue {
	int front = 0;
	int rear = -1;
	int size = 0;
	int[] arr = new int[4];
	public void enqueue(int data){
		if (isFull())
			throw new RuntimeException("queue is full");
		rear =  (rear + 1) % 4;
		arr[rear] = data;
		size++;
	}
	
	public int dequeue(){
		if (isEmpty())
			throw new RuntimeException("queue is empty");
		int data = arr[front];
		front = (front + 1) % 4;
		size--;
		return data;
	}
	public boolean isFull(){
		return size == 4;
	}
	
	public boolean isEmpty(){
		return size == 0;
	}
	
	public int peak(){
		if (isEmpty())
			throw new RuntimeException("queue is empty");
		return arr[front];
	}
	public void show(){
		for (int n = front ; n < size; n++){
			System.out.println(arr[n] + "");
		}
		System.out.println();
	}
}
