class Main {
    public static void main(String[] args) {

        int a[] = {1, 2, 3};
        int n = a.length;

        int k = 1 << n;   // total subsequences = 2^n

        for (int i = 0; i < k; i++) {

            int t = i;
            int c = 0;     // index in array

            while (t > 0) {

                int r = t % 2;

                if (r == 1) {
                    System.out.print(a[c] + " ");
                }

                t = t / 2;   // shift right
                c++;         // go to next element
            }

            System.out.println();
        }
    }
}
