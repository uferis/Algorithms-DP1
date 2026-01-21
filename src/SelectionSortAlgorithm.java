import java.util.Arrays;

public class SelectionSortAlgorithm {

    public static int[] selectionSort(int[] array) {
        int temporary, min;

        for (int i = 0; i < array.length - 1; i++) {
            min = i;
            for (int j = i; j < array.length; j++) {
                if (array[j] < array[min]) {
                    min = j;
                }
            }
            temporary = array[i];
            array[i] = array[min];
            array[min] = temporary;
        }

        return array;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(selectionSort(new int[] {7, 9, 1, 0, 32, 194, -12})));
    }
}
