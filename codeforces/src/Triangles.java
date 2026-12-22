import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Triangles {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        int t = Integer.parseInt(nextToken(br, st));
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            long w = Long.parseLong(next(br));
            long h = Long.parseLong(next(br));

            long ans = 0;

            ans = Math.max(ans, sideSpan(br) * h);
            ans = Math.max(ans, sideSpan(br) * h);
            ans = Math.max(ans, sideSpan(br) * w);
            ans = Math.max(ans, sideSpan(br) * w);

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }

    private static long sideSpan(BufferedReader br) throws IOException {
        int k = Integer.parseInt(next(br));
        long first = Long.parseLong(next(br));
        long last = first;
        for (int i = 1; i < k; i++) {
            last = Long.parseLong(next(br));
        }
        return last - first;
    }

    private static StringTokenizer currentTokenizer;

    private static String next(BufferedReader br) throws IOException {
        while (currentTokenizer == null || !currentTokenizer.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            currentTokenizer = new StringTokenizer(line);
        }
        return currentTokenizer.nextToken();
    }

    private static String nextToken(BufferedReader br, StringTokenizer st) throws IOException {
        return next(br);
    }
}
