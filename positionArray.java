import java.util.*;
public class positionArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter element to insert: ");
        int element = sc.nextInt();
        System.out.print("Enter position (1 to " + (n+1) + "): ");
        int pos = sc.nextInt();
        int newArr[] = new int[n + 1];
        for (int i = 0; i < pos - 1; i++) {
            newArr[i] = arr[i];
        }
        newArr[pos - 1] = element;
        for (int i = pos; i <= n; i++) {
            newArr[i] = arr[i - 1];
        }
        System.out.println("Array after insertion:");
        for (int i = 0; i < newArr.length; i++) {
            System.out.print(newArr[i] + " ");
        }
    }
}
