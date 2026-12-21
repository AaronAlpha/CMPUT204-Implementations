import java.util.ArrayList;
import java.util.Scanner;

public class InsertionSort{
  

  public static void insertionSort( ArrayList<Integer> A ) {
    int key, i;
    for ( int j = 1; j < A.size(); j++){
       key = A.get(j); // insert A[i] into the sorted list  A[i..i-1]
      
      i = j - 1;

      while (i >= 0 && A.get(i) > key) {
        A.set(i + 1, A.get(i)) ;
        i = i - 1;
      }// while
      A.set(i + 1, key);
    }// for


  }// insertion_sort



  public static void main(String[] args ){
      Scanner s = null;
      
      ArrayList<Integer> A = new ArrayList<>();
  
  
      try{
        s = new Scanner(System.in);
                          
        System.out.println("Please input numbers into the arrayList to be sorted: ");
        while (s.hasNextInt()){
          System.out.println("Please input numbers into the arrayList to be sorted: ");
          A.add(s.nextInt());
  
        }// while


       System.out.println("unsorted");
       for ( int a : A ){
          System.out.print(a + " ");
        }// unsorted
      
      System.out.println();  
       insertionSort(A);

        System.out.println("sorted");
       for ( int a : A ){
          System.out.print(a + " ");
      }// sorted
      System.out.println();  

    }// try

    finally {
      
      if( s != null ) s.close(); // closing the scanner


    }// finally


  }// main
  
}// insertionSort
