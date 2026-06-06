//From the given array, find the smallest element and swap it with the first element. Then find the second smallest element and swap it with the second element, and so on. This is called selection sort.
public class selectionsort{
    public static void selection(int arr[]){
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            int min = i;
            for(int j=i+1; j<n; j++){
                if(arr[j] < arr[min]){ // 1,2,3,4,5 // for(arr[j]>arr[min]) //5 4 3 2 1
                    min = j;
                }
            }
            //swap
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
    }
    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {5,4,3,2,1};
        selection(arr);
        printarr(arr);
    }
}
