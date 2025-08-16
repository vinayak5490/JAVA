import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SortingComparison {
    // Radix Sort
    public static void radixSort(int[] arr) {
        int maxVal = getMaxValue(arr);

        for (int exp = 1; maxVal / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    private static void countingSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        System.arraycopy(output, 0, arr, 0, n);
    }

    private static int getMaxValue(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }

    // Bucket Sort
    public static List<Integer> bucketSort(int[] arr) {
        int maxVal = getMaxValue(arr);
        int minVal = getMinValue(arr);
        int bucketSize = (maxVal - minVal) / arr.length + 1;
        int bucketCount = (maxVal - minVal) / bucketSize + 1;
        List<Integer>[] buckets = new ArrayList[bucketCount];

        for (int num : arr) {
            int index = (num - minVal) / bucketSize;
            if (buckets[index] == null) {
                buckets[index] = new ArrayList<>();
            }
            buckets[index].add(num);
        }

        List<Integer> sortedArr = new ArrayList<>();
        for (List<Integer> bucket : buckets) {
            if (bucket != null) {
                insertionSort(bucket);
                sortedArr.addAll(bucket);
            }
        }

        return sortedArr;
    }

    private static void insertionSort(List<Integer> list) {
        for (int i = 1; i < list.size(); i++) {
            int key = list.get(i);
            int j = i - 1;
            while (j >= 0 && key < list.get(j)) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    private static int getMinValue(int[] arr) {
        int min = arr[0];
        for (int num : arr) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        Random rand = new Random();
        int[] arr = new int[1000];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(10000);
        }

        int[] arrCopy = arr.clone();
        long startTime = System.nanoTime();
        radixSort(arr);
        long endTime = System.nanoTime();
        long radixSortTime = endTime - startTime;

        List<Integer> sortedBucket = bucketSort(arrCopy);
        long bucketSortTime = System.nanoTime() - endTime;

        System.out.println("Radix Sort Time: " + (radixSortTime / 1000000) + " milliseconds");
        System.out.println("Bucket Sort Time: " + (bucketSortTime / 1000000) + " milliseconds");
    }
}


