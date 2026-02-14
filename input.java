package input;

import java.util.*;

public class input {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name ");
        String name = sc.nextLine();

        System.out.print("your name is "+name);

        sc.close();
    }
    
}
