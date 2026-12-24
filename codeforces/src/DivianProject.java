import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class DivianProject {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int[][] building = new int[n][2];
            for (int i = 0; i < n; i++) {
                building[i][0] = arr[i];
                building[i][1] = i + 1;
            }

            Arrays.sort(building, (a , b) -> Integer.compare(b[0], a[0]));

            int[] dist = new int[n + 1];
            dist[0] = 0;
            long tot = 0;

            for (int i = 0; i < n; i++) {
                int d = (i / 2) + 1;
                tot += 2L * d * building[i][0];
                int origIdx = building[i][1];
                if (i % 2 == 0) {
                    dist[origIdx] = d;
                } else {
                    dist[origIdx] = -d;
                }
            }

            System.out.println(tot);
            for (int i = 0; i <= n; i++) {
                System.out.print(dist[i] + " ");
            }
            System.out.println();

        }
    }
}
