import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class BeautifulArray {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder("");
        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();
            long beauty = sc.nextLong();
            long sum = sc.nextLong();

            long remainder = sum - (k - 1) * (n - 1);
            long minBeauty = remainder < 0 ? 0 : remainder / k;
            long maxBeauty = sum / k;

            if (beauty < minBeauty || beauty > maxBeauty) {
                sb.append(-1).append("\n");
                continue;
            }

            long[] ans = new long[(int) n];
            ans[0] = beauty * k;
            long sumLeft = sum - ans[0];

            for (int i = 1; i < n; i++) {
                if (sumLeft >= k - 1) {
                    ans[i] = k - 1;
                    sumLeft -= (k - 1);
                } else {
                    ans[i] = sumLeft;
                    sumLeft = 0;
                    break;
                }
            }

            ans[0] += sumLeft;

            for (int i = 0; i < n; i++) {
                sb.append(ans[i]);
                if (i < n - 1) sb.append(" ");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }
}
