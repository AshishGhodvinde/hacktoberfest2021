
// Author : Ashish Ghodvinde
// date : 19/10/2025



public class findKthPositive {
    public static int kthPositive(int[] arr, int k){
        int start=0, end=arr.length-1;
        while(start<=end){
            int mid = start+(end-start)/2;
            int missing = arr[mid] - (mid+1);
            if(missing<k){
                start = mid+1;
            }else{
                end = mid-1;
            }
        }
        return start+k;
    }

    public static void main(String[] args) {
        int[] arr = {2,3,4,7,11};
        int k = 5;
        System.out.println(kthPositive(arr, k));
    }
}
