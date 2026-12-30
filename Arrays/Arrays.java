//finding minimum and maximum from an array
class Arrays {
    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5 }; //we can write array in any order (int arr[] = { 5, 1, 2, 3, 4};)
        int max=arr[0];
        int min=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i]; //cant writ arr[i] =  max or it will give the first variable as max i.e. 1
            } 
            if (min > arr[i]) {
                min = arr[i];
            }
        }
                System.out.println("Max value is: " + max); //shouldnt be written in loop or the same msg will be given every time
                  System.out.println("Min value is: " + min);
    }
}

// output->
//   javac Arrays.java

// java Arrays
// Max value is: 5
// Min value is: 1
