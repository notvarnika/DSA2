import java.util.Arrays;

public class ADA_ESE {
    public  static void insertionSort(int [] arr){
                System.out.println("0: " + Arrays.toString(arr));
                for (int i = 1; i < arr.length; i++) {
                    int key = arr[i];
                    int j = i - 1;
                    while (j >= 0 && arr[j] > key) {
                        arr[j + 1] = arr[j];
                        j--;
                    }
                    arr[j + 1] = key;
                    System.out.println( i + ": " + Arrays.toString(arr));
                }
                System.out.println("sorted:  " + Arrays.toString(arr));

    }
    public  static int factorial(int n){
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    public static void main(String[] args){
        //int[] nums = {12, 11, 13, 5, 6, 2, 9, 1};
        //insertionSort(nums);
        int fact = 5;
        int ans = factorial(5);
        System.out.println("factorial for 5: "+ans);

    }
}
