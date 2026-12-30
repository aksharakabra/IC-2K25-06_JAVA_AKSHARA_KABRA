//GETTING THE SUM OF AN ARRAY BY FOR EACH LOOP
import java.util.Scanner;

class Loop_each {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int arr[] = new int[6];
        System.out.println("Enter the elements of the array:");
        for(int i = 0; i< 6 ;i++){ //we didnt use for each loop here because for each is only good when we have to read only and not modify
            arr[i] = sc.nextInt();
        }
        int sum = 0;
        for (int x: arr){
            sum = sum+ x;
        }
        System.out.println("Sum of array elements: " + sum);
    }
}

// output->
// javac Loop_each.java

// java Loop_each
// Enter the elements of the array:
// 1
// 2
// 3
// 4
// 5
// 6
// Sum of array elements: 21
