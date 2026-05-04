import java.util.*;

class problem2 {
    public static int minOperations(int[] A, int K) {
        int n = A.length;

        for (int i = 1; i < n; i++) {
            if ((A[i] - A[0]) % K != 0) {
                return -1;
            }
        }

        int[] B = new int[n];
        for (int i = 0; i < n; i++) {
            B[i] = A[i] / K;
        }

        Arrays.sort(B);

        int median = B[n / 2];

        int ops = 0;
        for (int i = 0; i < n; i++) {
            ops += Math.abs(B[i] - median);
        }

        return ops;
    }

    public static void main(String[] args) {
        int[] A = { 2, 4, 6, 8, 10 };
        int K = 2;
        System.out.println(minOperations(A, K)); 
    }
}