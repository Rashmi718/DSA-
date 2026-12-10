import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MinimumLCM {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long n = Long.parseLong(st.nextToken());

            long a = 1;
            for (long i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    a = n / i;
                    break;
                }
            }

            out.append(a).append(" ").append(n - a).append("\n");
        }

        System.out.print(out);
    }
}
