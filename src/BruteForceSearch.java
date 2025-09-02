public class BruteForceSearch {
    public static int index(int key, int[] a) {
        // returns the index position of key in a if it exists
        for (int i = 0; i < a.length; i++)
            if (a[i] == key ) return i;
        // else, returns -1
        return -1;
    }

    public static void main(String[] args) {
        // read ints from args[0] and store in whitelist
        In whitefile = new In(args[0]);
        int[] whitelist = whitefile.readAllInts();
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
