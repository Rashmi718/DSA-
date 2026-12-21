import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Roof {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            int p = Integer.highestOneBit(n - 1);
            for (int i = p - 1; i >= 0; i--) {
                out.append(i).append(' ');
            }
            for (int i = p; i < n; i++) {
                out.append(i).append(' ');
            }
            out.append('\n');
        }

        System.out.print(out);
    }
}
