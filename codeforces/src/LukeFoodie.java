
import java.util.*;

public class LukeFoodie {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();

            long l = 0, r = 0;
            int ans = 0;

            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();

                long L = a - x;
                long R = a + x;

                if (i == 0) {
                    l = L;
                    r = R;
                } else {
                    long nl = Math.max(l, L);
                    long nr = Math.min(r, R);

                    if (nl > nr) {
                        ans++;
                        l = L;
                        r = R;
                    } else {
                        l = nl;
                        r = nr;
                    }
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
