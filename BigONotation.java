public class BigONotation {

//    O(1) — Constant Time
    public static int getFirstElement(int[] arr){
        return arr[0];
    }

//    O(log n) — Logarithmic Time (Binary Search)
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target)
                return mid;
            else if (arr[mid] < target)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }

//    O(n) — Linear Time
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    public static void main(String[] args) {
//        int result1 = getFirstElement(new int[]{1,2,3,4,5});
//        System.out.println("Hasil nya adalah " + result1);

//        int result2 = binarySearch(new int[]{1,2,3,4,5}, 3);
//        System.out.println("Hasil nya adalah " + result2);

        printArray(new int[]{1,2,3,4,5});
    }
}
