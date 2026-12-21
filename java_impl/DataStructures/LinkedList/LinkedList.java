public class LinkedList<T> implements LinkedListInterface<T> {
  
  private Node<T> root; // to access the whole list - we only need the root node
  private int size; // to help keep track of the num of ints in the list


  @Override 
  public void insert(T data) { // new node inserting would become the new root of the list
    Node<T> node = new Node<T>(data);
    node.setNextNode(root); // since this new node becomes the new root, this new node would refer to the old node of the list
    
    // now update the root
    root = node;
    size++;// incrementing the node

  }// insert





  @Override 
  public void remove(T data) {
    // when removing from a LinkedList, 2 cases to be checked 


    // 1) if the node is the root node
    if (root.getData().equals(data)){

      // then make the root the nextNode in the list; :. implicitly deleting the initial root
      root = root.getNextNode();

    }// if


    // 2) if the node is not the root node, and is some other node in between the head and tail of the list
    else {
      // :. we must loop over the list until we find the element to delete
      Node<T> currNode = root.getNextNode(); // have to start at the nexNode of the root, becoz we already cleared that the root node is no the node to be deleted by the id statement above

      // additionally have to keep track of the prevNode, becoz this will be our new node that references the nextNode of currNode
      Node<T> prevNode = root; // the previous node of each preceding node of the root - is the root itself - i understood this by realizing that we are going to be creating an obj of this class in our clientFile and in the middle of the LinkedList, each sub-LinkedList has a root and currNode and its nextNode
      // plus we verified that the prevNode is notNull from the if statement above


      while(currNode != null) { // notNull means that we haven't reached the end of the LinkedList
        if (currNode.getData().equals(data)){
          // access the previous node of currNode (prevNode/root) and assign the nextNode of currNode as the new nextNode of the prevNode (by keeping track of the prevNode - see above)
          prevNode.setNextNode(currNode.getNextNode());// making the prevNode (root) refer to the new nextNode (the currNode nextNode)
          break;

        }// if

        // if not this currNode is not the val, we update the currNode var to its nextNode, and 
        prevNode = currNode;
        currNode = currNode.getNextNode();

      }// while

    }// else 

    size--; // have to decrement the size of the list as we just removed an item from that list

  }// remove





  @Override 
  public void traverse(){
    // first check if the list isEmpty - if none, we can't travsrse the list
    if(isEmpty()) {
      System.out.println("List is empty");
    }// if

    // if not empty - have to iterate over all the items in the list
    Node<T> currNode = root;
    while(currNode != null) {
      System.out.print(currNode.getData() + " "); // displaying the data to the user
      currNode = currNode.getNextNode(); // make the currNode equal its nextNode

    }// while

  }// traverse


  public void traverseFull(){
    // first check if the list isEmpty - if none, we can't travsrse the list
    if(isEmpty()) {
      System.out.println("List is empty");
    }// if

    // if not empty - have to iterate over all the items in the list
    Node<T> currNode = root;
    while(currNode != null) {
      System.out.println(currNode); // displaying the data to the user
      currNode = currNode.getNextNode(); // make the currNode equal its nextNode

    }// while

  }// traverse

  @Override 
  public boolean isEmpty() { // using the size of our list as the test if it is empty
    return (size == 0);
  }// isEmpty

}// LinkedList

