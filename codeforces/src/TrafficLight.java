import java.util.*;
import java.io.*;

public class TrafficLight {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(System.out);
        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            char c = st.nextToken().charAt(0);
            String s = br.readLine().trim();

            if (c == 'g') {
                out.println(0);
                continue;
            }

            String doubled = s + s;
            int lastGreen = -1;
            int maxDist = 0;

            for (int i = 2 * n - 1; i >= 0; i--) {
                if (doubled.charAt(i) == 'g') {
                    lastGreen = i;
                }
                if (i < n && doubled.charAt(i) == c) {
                    maxDist = Math.max(maxDist, lastGreen - i);
                }
            }

            out.println(maxDist);
        }
        out.flush();
    }
}
