import java.io.*;
import java.util.*;

public class Divide{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());

            long ans = Long.MAX_VALUE;

            for (int add = 0; add <= 30; add++) {
                long curB = b + add;
                if (curB == 1) continue; // Dividing by 1 never reduces a

                long curA = a;
                long ops = add;

                while (curA > 0) {
                    curA /= curB;
                    ops++;
                }

                ans = Math.min(ans, ops);
            }

            sb.append(ans).append('\n');
        }
        System.out.print(sb);
    }
}
