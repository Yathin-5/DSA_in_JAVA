
// int[] numbers;  // preferred
// int numbers[];  // also valid

// numbers = new int[5];

// int[] numbers = {10, 20, 30};

// double[] prices = {1.5, 2.75};
// char[] letters = {'A', 'B'};
// String[] names = {"Ana", "Sam"};

// problem two sum 

import java.util.Scanner;

public class Arra {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);
        int[] arr = { 3, 2, 4 };  

        System.out.println("enter the required number :");
        int target = sc.nextInt();

        int box1,box2;

        for (int i=0;i<arr.length;i++){
            box1=arr[i];
            for (int j=i+1;j<arr.length;j++){
                box2=arr[j];
                if(target==box1+box2)
                {
                    System.out.println("the given number "+target+"="+box1+"+"+box2+" is possible ");
                    System.out.println("["+i+","+j+"]");
                }
            }
        }

    }
}




