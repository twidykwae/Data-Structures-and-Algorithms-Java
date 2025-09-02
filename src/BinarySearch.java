import java.util.Arrays;
public class BinarySearch {
    public static int index(int key, int[] a) {
        // returns the index position of key in a if it exists
        int lo = 0;
        int hi = a.length - 1;
        while ( lo <= hi ){
            int mid = lo + (hi-lo)/2;
            if ( key < a[mid]) hi = mid - 1;
            else if ( key > a[mid]) lo = mid + 1;
            else return mid;
        }
        // else, returns -1
        return -1;
    }

    public static void main(String[] args) {
        // read ints from args[0] and store in whitelist
        In whitefile = new In(args[0]);
        int[] whitelist = whitefile.readAllInts();

        Arrays.sort(whitelist);
        // read ints from args[1] and store in test
        In testfile = new In(args[1]);
        int[] testlist = testfile.readAllInts();
        // print each int in test that is not in whitelist
        for (int test:testlist){
            if (index(test, whitelist) == -1 ){
                StdOut.println(test);
            }
        }
    }
}
