import java.util.ArrayList;
import java.util.Scanner;

public class QuickSort{
  

  public static int partition(ArrayList<Integer> A, int p, int r) {
    int pivot = A.get(r);
    if(p != 0){
      i = p - 1;
    } // can't do i = p - 1 directly as, unlike the lecture slides and convention to use 1-based indexing, java is 0-based indexing, and doing p - 1, then i = -1 which would be a mess



  }// partition


  public static void quickSort( ArrayList<Integer> A, int p, int r ) {
    // A is the list, p the index of the first elem of the list, r the last index of the list 

      int q = partition(A, p, r); // the pivot val


  }// quickSort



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

       quickSort(A, 0, A.size() - 1);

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
