import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class SwapDelete {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            String s = br.readLine().trim();
            int zeros = 0;
            int ones = 0;

            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '0') {
                    zeros++;
                } else {
                    ones++;
                }
            }

            int ans = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '0') {
                    if (ones > 0) {
                        ones--;
                    } else {
                        ans = s.length() - i;
                        break;
                    }
                } else {
                    if (zeros > 0) {
                        zeros--;
                    } else {
                        ans = s.length() - i;
                        break;
                    }
                }
            }
            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
