package Pratice_code;

public class Stocks_buys {
    static void main(String[] args) {
        int [] arr = {1,9,7,6,4,8};
        System.out.println(execution(arr));
    }
    static int execution(int [] arr){
        int min_price = Integer.MAX_VALUE;
        int max_price = 0;

        for (int i = 0; i < arr.length ; i++) {
            int today_price = arr[i];

            if (today_price < min_price){
                 min_price = today_price;
            }

            int temp = today_price - min_price;

            if (temp > max_price ){
                max_price = temp;
            }
        }
        return max_price;
    }
}
