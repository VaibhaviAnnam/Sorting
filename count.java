public class count{
    public static void count(int arr[]){
        int larg =Integer.MIN_VALUE;    
       
        for(int i=0; i<arr.length;i++){
            larg = Math.max(larg, arr[i]);
        }
        int count[] = new int[larg+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }
        //sorting ascending order
        int j =0;
        for(int i=0; i<count.length; i++){
            while(count[i] >0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
        //sorting descending order
        /*int j =0;
        for(int i=count.length-1; i>=0; i--){
            while(count[i] >0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }*/
       
    }
    public static void printarr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {1,4,1,2,7,5,2};
        count(arr);
        printarr(arr);
    }
}