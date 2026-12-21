public interface LinkedListInterface<T> { // creating a generic interface 
  
  // this interface holds the functionalities offered by our LinkedList class
  
  public void insert(T data);

  public void remove(T data);
  
  public void traverse(); // to print out the items in this list

  public boolean isEmpty(); // checking if the list holds data or not

}// interface - LinkedList
