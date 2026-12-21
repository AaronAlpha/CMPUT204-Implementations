public class Node<T> {

  private final T data;
  
  private Node<T> nextNode = null; // points to the nextNode in the LinkedList; which would be null if at the end of the linkedList


  public Node(T data){
    this.data = data; // the data assigned to a new object

  }// constructor


  public T getData() {
	return data;
  }// getData

  public Node<T> getNextNode() {
	return nextNode;
  }// getNextNode (reference)

  public void setNextNode(Node<T> nextNode) {
	this.nextNode = nextNode;
  }// setNextNode (reference)
  
  public String toString(){
     return "Data: " + this.data + "; nextNode: " + this.nextNode; 

  }

}// Node
