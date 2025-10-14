import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] arr = new int[10];
        int size = 5;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter " + size + " elements:");
        for (int j = 0; j < size; j++) {
            arr[j] = scanner.nextInt();
        }

        System.out.println("Current array:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }


        System.out.println("Enter the index to insert:");
        int ind = scanner.nextInt();
        System.out.println("Enter the element to insert:");
        int ele = scanner.nextInt();

        for (int k = size - 1; k >= ind; k--) {
            arr[k + 1] = arr[k];
        }
        arr[ind] = ele;
        size++;

        System.out.println("Array after insertion:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }


        System.out.println("Enter the index to delete:");
        int ind1 = scanner.nextInt();
        for (int j = ind1; j < size - 1; j++) {
            arr[j] = arr[j + 1];
        }
        size--;

        System.out.println("Array after deletion:");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i]);
        }


        System.out.println("Enter data to search:");
        int data = scanner.nextInt();

        int found = -1;
        for (int k = 0; k < size; k++) {
            if (arr[k] == data) {
                found = k;
                break;
            }
        }

        if (found != -1)
            System.out.println("Element found at index: " + found);
        else
            System.out.println("Element not found.");
    }
}
