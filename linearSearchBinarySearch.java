import java.lang.reflect.Array;

public class linearSearchBinarySearch {
    public static boolean linearsearch(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                System.out.println("Element is present at index " + i);
                return true;
            }
        }
        System.out.println("Element is not present");
        return false;
    }

    public static boolean binarysearch(int arr[], int key) {
        int start = arr[0];
        int end = arr[arr.length - 1];
        while (start <= end) {
            int mid = (start + end) / 2;
            if (arr[mid] == key) {
                System.out.println("Element is present");
                return true;
            } else if (arr[mid] < key) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }
        System.out.println("element is not present");
        return false;

    }

    public static int[] bubblesort(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; i++) {
                if (arr[i] > arr[i + 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }
        return arr;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        // linearsearch(arr,4);
        int arr1[] = bubblesort(arr);
        binarysearch(arr1, 4);

    }
}