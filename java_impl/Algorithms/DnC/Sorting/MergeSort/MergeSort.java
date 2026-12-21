import java.util.ArrayList;
import java.util.Scanner;

public class MergeSort {

    
    public static ArrayList<Integer> mergeSort(ArrayList<Integer> A, int lo, int hi){
        ArrayList<Integer> tmp = new ArrayList<>();
        if (lo < hi) {
            int mid = (int) Math.ceil( ( lo + hi ) / 2 );

            mergeSort(A, lo, mid);
            mergeSort(A, mid + 1, hi);

            tmp = Merge.merge(A, lo, mid, hi);

        }// if
    
       return tmp;
    }// merge_sort


    public static void main(String[] args){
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
      
      A = mergeSort(A, 0, A.size() - 1);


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


}// mergeSort
