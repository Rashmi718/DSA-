import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BlackAndWhite{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            String s = br.readLine().trim();

            int whiteCount = 0;
            for (int i = 0; i < k; i++) {
                if (s.charAt(i) == 'W') {
                    whiteCount++;
                }
            }

            int minRepaints = whiteCount;

            for (int i = k; i < n; i++) {
                if (s.charAt(i) == 'W') {
                    whiteCount++;
                }
                if (s.charAt(i - k) == 'W') {
                    whiteCount--;
                }
                if (whiteCount < minRepaints) {
                    minRepaints = whiteCount;
                }
            }

            out.append(minRepaints).append('\n');
        }

        System.out.print(out);
    }
}
