package automata;

import java.util.Scanner;


public class Lab_act2 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Input: ");
        String str = input.nextLine();
        
        if (isAccepted(str)) {
            System.out.println("Output: Accepted");
        } else {
            System.out.println("Output: Rejected");
        }
        
        input.close();
    }
    
    public static boolean isAccepted(String str) {
        
        String state = "q0";
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
            if (ch != 'a' && ch != 'b') {
                return false;
            }
            
            if (state.equals("q0")) {
                if (ch == 'a') {
                    state = "q1"; 
                }
            } 
            else if (state.equals("q1")) {
                if (ch == 'b') {
                    state = "q2"; 
                } else if (ch == 'a') {
                    state = "q1";
                }
            } 
            else if (state.equals("q2")) {
                state = "q2";
            }
        }
        
        return state.equals("q2");
    }
}