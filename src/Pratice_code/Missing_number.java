package Pratice_code;

public class Missing_number {
    static void main(String[] args) {
        int [] arr = {1,2,4,5};
        int res = execution(arr);
        System.out.println(res);
    }

    static int execution(int [] arr){
        int n = arr.length+1;
        int expected = n * (n+1) /2;
        int actual_sum = 0;

        for (int num : arr){
            actual_sum+=num;
        }
        return expected-actual_sum;
    }
}
