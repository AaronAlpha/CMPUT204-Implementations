import java.util.ArrayList;

public class MaxHeapify {

  public MaxHeapify(){


  }// default constructor


  public static void maxHeapify(ArrayList<Integer> A, int i) {
    int lc = 2*i + 1;     // getting the leftchild of the parent index, i
    int rc = 2*i + 2; // getting the rightchild of the parent index, i
    int largest = i;  // largest is currently assumed to be the parent of the lc and rc

    if (lc <= A.size() && A.get(lc) > A.get(largest)){
      largest = lc;
    }// is the leftchild the larger val than the val @ the largest index?

    if (rc <= A.size() && A.get(rc) > A.get(largest)){
      largest = rc;
    }// is the rightchild the larger val than the val @ the largest index, or the val at the lc index?

    
    if (largest != i){          // if i is not the curr largest, as assigned earlier, 
      int temp = A.get(i);
      A.set(i, A.get(largest)); // then swap the ith val with the curr largest index val
      A.set(largest, temp);     // and make the largest index val the initial val at i (largest index would be lc or rc)
      // :. the above 3 lines represent the exchange
      maxHeapify(A, largest);
    }// swap/exchange to determine the curr largest val in the sub-heap

  }// maxHeapify



}// class
