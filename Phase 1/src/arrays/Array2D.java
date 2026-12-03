import java.util.Arrays;

public class Array2D {

    public static void main(String[] args) {
        int[] arr = { 11, 5, 6 };


        int[][] arr2d1 = { { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5 }, { 1, 2, 3, 4, 5 } };
        arr2d1[0][1] = 20;
        System.out.println(Arrays.deepToString(arr2d1));
        System.out.println(Arrays.toString(arr));

        System.out.println(arr2d1.length);
        System.out.println(arr2d1[0].length);

        for (int i = 0; i < arr2d1.length; i++) {
            for (int j = 0; j < arr2d1[i].length; j++) {
                System.out.print(arr2d1[i][j] + "_");
            }
        }

        // enhanced for loop
        for (int value : arr) {
            System.out.println("arr" + value);
        }

        for (int[] subArray : arr2d1) {
            for (int value : subArray) {
                System.out.println("arr" + value);

            }
        }

        // sum of all element and row total
        int total = 0;
        int rowIndex = 0;
        for (int i = 0; i < arr2d1.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < arr2d1[i].length; j++) {
                total += arr2d1[i][j];
                rowSum += arr2d1[i][j];
            }
            System.out.println("rowSum" + rowSum);
        }
        System.out.println("total: " + total);

        // col sum
        int cols = arr2d1[0].length;

        for (int i = 0; i < cols; i++) {
            int colSum = 0;
            for (int j = 0; j < arr2d1.length; j++) {
                colSum += arr2d1[j][i];
            }
            System.out.println("col sum: " + colSum);
        }

        // largest ele and search ele

        int largeEle = 0;
        int target = 20;
        String targetEleIndex = "";
        for (int i = 0; i < arr2d1.length; i++) {
            for (int j = 0; j < arr2d1[i].length; j++) {
                if(arr2d1[i][j] > largeEle){
                    largeEle = arr2d1[i][j];

                }
                if(arr2d1[i][j] == target){
                    targetEleIndex = "targated element is on row: " + i + " and column " + j + "";
                }
            }
            
        }
        System.out.println("targetEleIndex: " + targetEleIndex);
        System.out.println("largest ele: " + largeEle);


        // transpose

        int [][] transposeArray = new int [arr2d1[0].length][arr2d1.length];

        for (int i = 0; i < arr2d1.length; i++) {
            for (int j = 0; j < arr2d1[0].length; j++) {
                transposeArray[j][i] = arr2d1[i][j];
            }
        }
        System.out.println(Arrays.deepToString(transposeArray));
    }
}
