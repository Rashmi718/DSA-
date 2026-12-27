import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class DoubleEndedStrings {
    public static int longestCommonSubstringLength(String a, String b) {
        int maxLen = 0;
        for (int i = 0; i < a.length(); i++) {
            for (int j = i + 1; j <= a.length(); j++) {
                String sub = a.substring(i, j);
                if (b.contains(sub)) {
                    maxLen = Math.max(maxLen, sub.length());
                }
            }
        }
        return maxLen;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            String a = br.readLine();
            String b = br.readLine();

            int com = longestCommonSubstringLength(a, b);
            int tot = a.length() + b.length() - 2 * com;
            System.out.println(tot);
        }
    }
}
