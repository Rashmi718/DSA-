package contest.Contest_Round_1140;


import java.io.*;
import java.util.*;

public class Question2 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());

            int[] pos = new int[n + 1];
            StringTokenizer st = new StringTokenizer("");

            for (int i = 1; i <= n; i++) {
                while (!st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }

                int x = Integer.parseInt(st.nextToken());
                pos[x] = i;
            }

            long ans = 0;
            int cur = 1;

            for (int i = n; i >= 1; i--) {
                ans += Math.abs(cur - pos[i]);
                cur = pos[i];
            }

            System.out.println(ans);
        }
    }
}
