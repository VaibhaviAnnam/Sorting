import java.util.Arrays;
import java.util.Collections;
public class insertionsort{
    public static void insertionsort(Integer num[]){
        for(int i=1; i<num.length; i++){
            Integer curr = num[i];
            int prev = i-1;
            //finding out the correct position to insert
            while(prev >= 0 && num[prev] > curr){ // while(prev >= 0 && num[prev] < curr) for descending order
                num[prev + 1] = num[prev];
                prev--;
            }
            //insertion
            num[prev + 1] = curr;
        }
    }
    /*public static void printarray(Integer num[]){
        for(int i=0; i<num.length; i++){
            System.out.print(num[i] + " ");
        }
    }*/
    public static void main(String[] args) {
        Integer num[] = {6,3,9,5,2,8};
        //insertionsort(num);
        Arrays.sort(num); // built in function for sorting
        System.out.println("Ascending order:");
       // printarray(num);

        Arrays.sort(num, Collections.reverseOrder()); // for descending order
        System.out.println("\nDescending order:");
       // printarray(num);
    }
}