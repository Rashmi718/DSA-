import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Shoe {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            int[] s = new int[n];
            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                s[i] = Integer.parseInt(st.nextToken());
            }

            int[] p = new int[n];
            boolean ok = true;
            int l = 0;

            while (l < n) {
                int r = l;
                while (r + 1 < n && s[r + 1] == s[l]) {
                    r++;
                }
                if (l == r) {
                    ok = false;
                    break;
                }
                for (int i = l; i < r; i++) {
                    p[i] = i + 2;
                }
                p[r] = l + 1;
                l = r + 1;
            }

            if (!ok) {
                out.append("-1\n");
            } else {
                for (int i = 0; i < n; i++) {
                    if (i > 0) out.append(' ');
                    out.append(p[i]);
                }
                out.append('\n');
            }
        }

        System.out.print(out);
    }
}
