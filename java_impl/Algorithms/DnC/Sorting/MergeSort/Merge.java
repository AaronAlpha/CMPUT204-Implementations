import java.util.ArrayList;

public class Merge {
  // private ArrayList<Integer> A; 
  //
  // public merge(ArrayList<Integer> A){
  //   this.A = A;
  // }// constructor

  public static ArrayList<Integer> merge(ArrayList<Integer> A, int lo, int mid, int hi){
    ArrayList<Integer> B = new ArrayList<>(), C = new ArrayList<>(); 
    
    for(int i = 0; i < mid - 1 ; i++) {
      B.add(i);
    }
    for(int i = mid; i < hi ; i++) {
      C.add(i);
    }
    ArrayList<Integer> result = new ArrayList<>();

    while(B.size() > 0 && C.size() > 0){

      if (B.get(0) < C.get(0)){
        result.add(B.get(0));
        B.remove(0);
      } else {
        result.add(C.get(0));
        C.remove(0);
      }// if-else

    }// while
    
    
    for(int i = 0; i < B.size() ; i++) {
      result.add(B.get(i));
    }
    for(int i = 0; i < C.size() ; i++) {
      result.add(C.get(i));
    }

    A = result;
    return A;
  }// merge func


}// merge class
