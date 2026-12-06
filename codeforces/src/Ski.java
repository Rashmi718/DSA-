import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Ski {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int t = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int q = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());
            int len = 0;
            long ans = 0;

            for (int i = 0; i < n; i++) {
                int a = Integer.parseInt(st.nextToken());
                if (a <= q) {
                    len++;
                } else {
                    len = 0;
                }

                if (len >= k) {
                    ans += (len - k + 1);
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
