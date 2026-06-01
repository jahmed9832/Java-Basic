import java.util.Scanner;
import java.util.Arrays;

public class array {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter size: ");
        int size = scn.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i < arr.length;i++){
            arr[i] = scn.nextInt();
        }
        for(int i = 0; i < arr.length;i++){
            System.out.println(arr[i]);
        }
        scn.close();
        // all the in built operation of java
        // sorting
        Arrays.sort(arr);
        // printing full array;
        System.out.println("Sorted array: " + Arrays.toString(arr));
        // binary search
        int index = Arrays.binarySearch(arr,5);
        System.out.println(index);
        // copy elements
        int[] newArr = Arrays.copyOf(arr,arr.length);
        System.out.println(Arrays.toString(newArr));
        // equality check
        boolean eql = Arrays.equals(arr,newArr);
        System.out.println(eql);
    }
}
