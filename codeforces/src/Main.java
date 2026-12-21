import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

public class Main {

    private static int func(int m , int n){
        int min = m;
        int full = (1 << n) - 1;
        for(int i = 1; i < n ; i++){
            int r = ((m << i)) | (m >>> (n - i)) & full;
            if(r < min){
                min = r;
            }
        }

        return min;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        HashMap<Integer , Double> map = new HashMap<>();
        map.put(0 , 1.0);

        for(int i = 0; i < n; i++){
            double w = 0.0;
            HashMap<Integer , Double> temp = new HashMap<>();
            for(Map.Entry<Integer,Double> entry: map.entrySet()){
                int m = entry.getKey();
                double v = entry.getValue();
                if(v == 0) continue;

                double timeWait = 0.0;
                for(int j = 0 ; j < n ; j++){
                    int wait = 0;
                    int pos = j;
                    while ((m & (1 << pos)) != 0){
                        wait++;
                        pos= (pos + 1) % n;
                    }
                    timeWait += wait;
                    int next = func(m | (1 << pos) , n);
                    temp.merge(next , v /n , Double::sum);
                }

                w += v * (timeWait / n);
            }
            System.out.printf("%.10f%n" , w);
            map = temp;
        }
    }
}
