package Pratice_code;

import java.util.Arrays;

public class Move_zeros {
    static void main(String[] args) {
        int arr [] ={1,0,2,0,7,9,0,13};
//        System.out.println(execution(arr));
        execution(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void execution(int [] arr){
        int j = 0;
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i]!=0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }

    }
}
