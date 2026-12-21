package Pratice_code;

import java.util.Scanner;

public class First_Non_Repeating_Character {
    static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        System.out.println(execution(s));
    }
    static char execution(String s){
        int [] arr = new int[256];
        for (int i = 0; i <s.length() ; i++) {
            char c = s.charAt(i);
            arr[c]++;
        }
        for (int i = 0; i <s.length() ; i++) {
            char c = s.charAt(i);
            if (arr[i] == 0) return c;

        }
        return 0;
    }
}
