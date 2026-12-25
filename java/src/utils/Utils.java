package utils;

public class Utils {
    
    /** 
     * Finding the index of an item in an array
     * @param arr - an array to search in
     * @param item - the item to find
     * @return The index
     * @since v0.1
     */
    public static int findIndex(Object[] arr, Object item) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(item))
                return i;
        }
        return -1;
    }

    /** 
     * Sum all the values in an array
     * @param arr - the array to sum from
     * @return The sum of the array
     * @since v0.1
     */
    public static int sumArray(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    /** 
     * Get the current time
     * @return The current time in milliseconds
     * @since v0.1
     */
    public static long now() {
        return System.currentTimeMillis();
    }
}