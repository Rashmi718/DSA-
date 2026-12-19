import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class RedvsBlue {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            int base = r / (b + 1);
            int extra = r % (b + 1);

            for (int i = 0; i <= b; i++) {
                int count = base + (i < extra ? 1 : 0);
                for (int j = 0; j < count; j++) {
                    out.append('R');
                }
                if (i < b) {
                    out.append('B');
                }
            }
            out.append('\n');
        }

        System.out.print(out);
    }
}
