import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DistinctSplits {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();

            int[] pref = new int[n];
            boolean[] seenPref = new boolean[26];
            int count = 0;

            for (int i = 0; i < n; i++) {
                int idx = s.charAt(i) - 'a';
                if (!seenPref[idx]) {
                    seenPref[idx] = true;
                    count++;
                }
                pref[i] = count;
            }

            int[] suff = new int[n];
            boolean[] seenSuff = new boolean[26];
            count = 0;

            for (int i = n - 1; i >= 0; i--) {
                int idx = s.charAt(i) - 'a';
                if (!seenSuff[idx]) {
                    seenSuff[idx] = true;
                    count++;
                }
                suff[i] = count;
            }

            int max = 0;
            for (int i = 0; i < n - 1; i++) {
                max = Math.max(max, pref[i] + suff[i + 1]);
            }

            out.append(max).append('\n');
        }
        System.out.print(out);
    }
}
