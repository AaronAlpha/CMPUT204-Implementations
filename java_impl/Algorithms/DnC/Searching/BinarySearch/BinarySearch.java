import java.util.ArrayList;
import java.util.Scanner;


public class BinarySearch {

  
  public static int binarySearch(ArrayList<Integer> A, int lo, int hi, int key){
    // only accepts a sorted list
    // binarySearch returns the index it was found at
    int mid = (int) Math.ceil( (lo + hi) / 2 );

    if ( lo > hi ) return -1;
    if ( A.get(mid) == key ) return mid;

    else if ( mid > key ) {
      return binarySearch(A, lo, mid, key);
    } 
    else {
      return binarySearch(A, mid + 1, hi, key);
    }


  }// 

  public static void main(String[] args){
      Scanner s1 = null;
      
      ArrayList<Integer> A = new ArrayList<>();

      int key = 0;
  
  
      try{
        s1 = new Scanner(System.in);
                          
        System.out.println("Please input numbers into the arrayList to be sorted: ");
        while (s1.hasNextInt()){
          System.out.println("Please input numbers into the arrayList to be sorted: ");
          A.add(s1.nextInt());
  
        }// while

        System.out.println("Please select an item to search for: ");
        if(s1.hasNextInt()){
          key = s1.nextInt();
        }// if

        InsertionSort.insertionSort(A); // accessing the InsertionSort to call insertionSort and sort the array before passing it into BinarySearch

        System.out.println("Index for key found at: " + binarySearch(A, 0, A.size()-1, key));  
      

    }// try

    finally {
      
      if( s1 != null ) s1.close(); // closing the scanner


    }// finally


  }// main


}// BinarySearch

