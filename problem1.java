
class problem1 {
    public static int maxCyclicSubstringSum(String s) {
        int n = s.length();
        String t = s + s;

        int[] freq = new int[26];
        int l = 0, sum = 0, maxSum = 0;

        for (int r = 0; r < t.length(); r++) {
            int idx = t.charAt(r) - 'a';

            while (freq[idx] > 0) {
                int leftIdx = t.charAt(l) - 'a';
                freq[leftIdx]--;
                sum -= (leftIdx + 1);
                l++;
            }

            freq[idx]++;
            sum += (idx + 1);

            if (r - l + 1 > n) {
                int leftIdx = t.charAt(l) - 'a';
                freq[leftIdx]--;
                sum -= (leftIdx + 1);
                l++;
            }

            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        String s = "abca";
        System.out.println(maxCyclicSubstringSum(s)); 
    }
}