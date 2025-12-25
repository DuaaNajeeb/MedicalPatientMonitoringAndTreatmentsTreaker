package application;



public class Node<T extends Comparable<T>> implements Comparable<Node> {
	private T data;
	private Node next;
	private Node prev;

	public Node(T data) {
		this.data = data;

	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}

	public Node getPrev() {
		return prev;
	}

	public void setPrev(Node prev) {
		this.prev = prev;
	}
	
	

	@Override
	public String toString() {
		return "Data : " + data;
	}

	@Override
	public int compareTo(Node o) {
		
		
		return o.data.compareTo(this.data);
	}

}

