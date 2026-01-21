import java.util.Arrays;

public class BubbleSortAlgorithm {
    public static int[] bubbleSort(int[] array){

        int temporary;
        boolean swapped;
        for (int i = 0; i < array.length - 1 ; i++) {
            swapped = false; // Resets the flag
            for (int j = 0; j < array.length - 1 - i; j++) {
                if (array[j] > array[j+1]) {

                    // swapping the elements
                    temporary = array[j];
                    array[j] = array[j+1];
                    array[j+1] = temporary;
                    swapped = true;
                }
            }
            // if no two elements were ever swapped,
            // it means that the list is in order and
            // there's no need to go through it again
            if (!swapped){
                break;
            }
        }

        return array;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(bubbleSort(new int[] {2, 1, 5, 7, 9, 6, -69})));
    }
}
