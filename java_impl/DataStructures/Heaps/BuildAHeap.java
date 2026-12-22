import java.util.ArrayList;

public class BuildAHeap {
  

  // don't need a constructor, the following func does not return anything, it just modifies the curr provided ArrayList into a heap, so the func is made static to call directly from this class

  public static void buildAHeap(ArrayList<Integer> A){
    
    int sizeA = A.size(); // heapsize
    
    // the iterating index i is assigned the ceil-ing of the length(A)/2, which heap-wise, represents the last non-leaf node! (i.e. the last node with children/leaves)
    for(int i = (int) Math.ceil(A.size() / 2) - 1; i >= 0; i--){
      MaxHeapify.maxHeapify(A, i); // call the MaxHeapify.maxHeapify method
    }// for

  }// buildAHeap




}// class
