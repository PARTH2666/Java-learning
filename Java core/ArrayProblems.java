import java.util.Arrays;

public class ArrayProblems {
    public static void main(String[] args) {
        int[] arr = { 1, 8, 2, 9, 6, 3, 7 };
        int[] arr1 = { 1, 3, 2, 3, 3, 1, 9, 0, 1 };

        // selectionSort(arr);
        // bubbleSort(arr);
        // System.out.println(Arrays.toString(arr));

        // int value = binarySearch(arr1, 12);
        // System.out.println("value: " + arr[value]);
        // digitCounter(arr1);

        int[] new_array = new int[arr.length + arr1.length];
        int count = 0;
        for (int i = 0; i < new_array.length; i++) {
        
            if (i < arr.length) {
                new_array[i] = arr[i];
                count++;
            }

        }

        for (int i = 0; i < arr1.length; i++) {
              if(count >= arr.length){
                new_array[count] = arr1[i];
                count++;
              }
        }

     
        System.out.println(Arrays.toString(new_array) + "new_array");
        // arr[7] = 9;
        // System.out.println(Arrays.toString(arr));
    }

    static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIndex = i;
            for (int j = i; j < a.length; j++) {
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            swap(a, i, minIndex);
        }
    }

    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1; j++) {
                if (a[j] > a[j + 1]) {
                    swap(a, j, j + 1);
                }
            }
        }
    }

    static int binarySearch(int[] a, int target) {
        int low = 0;
        int high = a.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] == target) {
                return mid;
            } else if (a[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    static void digitCounter(int[] a) {
        int[] count = new int[10];

        for (int x : a) {
            count[x]++;
        }

        System.out.println(Arrays.toString(count));

    }
}
