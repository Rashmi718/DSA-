package contest.Contest_Round_1140;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Question1 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            int n = Integer.parseInt(br.readLine());
            int[] arr = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int i = 0; i< n ; i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }

            int min = Integer.MAX_VALUE;
            for(int i = 0; i < n ; i++){
                if(arr[i] % 3 == 1){
                    min = Math.min(min , arr[i]);
                }else if(arr[i] % 3 == 0 && arr[i] > 3){
                    min = Math.min(min , arr[i]);
                }
            }

            int ans = min == Integer.MAX_VALUE ? -1 : min;
            System.out.println(ans);
        }
    }
}
