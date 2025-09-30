package vn.hn;


public class DataStructures {
	public static void main(String[] args) {
//		LinkedList nums = new LinkedList();
//
//		nums.add(1);
//		nums.add(5);
//
//		nums.addFirst(6);
//
//		nums.delete(6);
//		nums.printValues();
		
		
//		Stack stack = new Stack();
//		stack.push(5);
//		stack.push(8);
//		stack.pop();
//		stack.push(4);
//		stack.push(7);
//
//		stack.printStack();
		
		
		// Queue queue = new Queue();
		
		// queue.enqueue(5);
		// queue.enqueue(8);
		// queue.enqueue(9);
		// queue.enqueue(6);
		
		// queue.show();

		BinaryTree tree = new BinaryTree();
		tree.insert(5);
		tree.insert(3);
		tree.insert(7);
		tree.insert(1);
		tree.insert(4);
		tree.inorder();
	}
}
