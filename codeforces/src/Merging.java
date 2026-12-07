import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Merging {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            int[] a = new int[n];
            int[] b = new int[n];

            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                b[i] = Integer.parseInt(st.nextToken());
            }

            int[] maxA = new int[2 * n + 1];
            int[] maxB = new int[2 * n + 1];

            int count = 1;
            for (int i = 1; i < n; i++) {
                if (a[i] == a[i - 1]) {
                    count++;
                } else {
                    maxA[a[i - 1]] = Math.max(maxA[a[i - 1]], count);
                    count = 1;
                }
            }
            maxA[a[n - 1]] = Math.max(maxA[a[n - 1]], count);

            count = 1;
            for (int i = 1; i < n; i++) {
                if (b[i] == b[i - 1]) {
                    count++;
                } else {
                    maxB[b[i - 1]] = Math.max(maxB[b[i - 1]], count);
                    count = 1;
                }
            }
            maxB[b[n - 1]] = Math.max(maxB[b[n - 1]], count);

            int ans = 0;
            for (int x = 1; x <= 2 * n; x++) {
                ans = Math.max(ans, maxA[x] + maxB[x]);
            }

            sb.append(ans).append('\n');
        }

        System.out.print(sb);
    }
}
