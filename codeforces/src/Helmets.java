import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class Helmets{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            long p = Long.parseLong(st.nextToken());

            long[] a = new long[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Long.parseLong(st.nextToken());
            }

            long[][] pairs = new long[n][2];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                pairs[i][0] = Long.parseLong(st.nextToken());
                pairs[i][1] = a[i];
            }

            Arrays.sort(pairs, (x, y) -> Long.compare(x[0], y[0]));

            long ans = p;
            long rem = n - 1;

            for (int i = 0; i < n && rem > 0; i++) {
                if (pairs[i][0] >= p) {
                    break;
                }
                long canShare = Math.min(rem, pairs[i][1]);
                ans += canShare * pairs[i][0];
                rem -= canShare;
            }

            ans += rem * p;
            sb.append(ans).append("\n");
        }

        System.out.print(sb);
    }
}
