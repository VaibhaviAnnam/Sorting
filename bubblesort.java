//sorting array in ascending order using bubble sort 
//From the given array, compare the adjacent elements and swap if they are in the wrong order. After the first pass, the largest element will be at the end of the array. Repeat this process for all elements until the array is sorted.
public class bubblesort{
    public static void bubble(int arr[]){
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            int swap=0;
            for(int j=0; j<n-i-1; j++){
                if(arr[j] > arr[j+1]){ // for(arr[j] < arr[j+1]) // for descending order  // 5 4 3 2 1
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap++;
                }
            }
            if(swap == 0) {
                System.out.println("Array is already sorted");
                break;
               
            }
        }
    }
    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        bubble(arr);
        printarr(arr);
    }
}


