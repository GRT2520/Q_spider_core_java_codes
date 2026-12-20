package Pratice_code;

public class Binary_search {
    static void main(String[] args) {
        int arr [] = {1,2,6,7,9,15};
        int target = 6;
        System.out.println(binary_search(arr,target));
    }
    static int binary_search(int arr [] , int target){
        int start =0;
        int end = arr.length-1;

        while (start<=end){
            int mid = (start+end) /2;
            if (arr[mid] < target){
                end = mid-1;
            } else if (arr[mid] >target) {
                start = mid + 1;
            }
            else return mid;
        }
        return -1;
    }
}
