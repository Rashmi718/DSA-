package contest.Contest_Round_1140;


import java.io.*;
import java.util.*;

public class Question3 {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws IOException {

        int t = Integer.parseInt(next());

        while (t-- > 0) {

            int n = Integer.parseInt(next());
            long x = Long.parseLong(next());

            long prev = 0;
            StringBuilder sb = new StringBuilder();

            boolean possible = true;

            for (int i = 0; i < n; i++) {

                long a = Long.parseLong(next());

                long v1 = a;
                long v2 = a + x;
                long v3 = a * x;

                long best = Long.MAX_VALUE;
                char op = '-';

                if (v1 >= prev && v1 < best) {
                    best = v1;
                    op = '-';
                }

                if (v2 >= prev && v2 < best) {
                    best = v2;
                    op = '+';
                }

                if (v3 >= prev && v3 < best) {
                    best = v3;
                    op = '*';
                }

                if (best == Long.MAX_VALUE) {
                    possible = false;
                } else {
                    prev = best;
                }

                sb.append(op);
            }

            System.out.println(possible ? sb : "-1");
        }
    }
}
