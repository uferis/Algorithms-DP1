public class BinarySearchAlgorithm {

    public static void binarySearch (int[] array, int key) {
        int low = 0;
        int high = array.length-1;
        int mid = 0;
        boolean found = false;

        while((low <= high) && !found) {
            mid = (low + high) / 2;
            if(array[mid] == key){ // our "base case"
                found = true;
            } else if (array[mid] < key) {
                low = mid+1;
            } else {
                high = mid-1;
            }
        }

        if(found) {
            System.out.println("The key was located in index " + mid);
        } else {
            System.out.println("The key was not found");
        }


    }

    public static void main(String[] args) {
        binarySearch(new int[] {1, 2, 4, 7, 9, 11, 15}, 15);
    }
}
