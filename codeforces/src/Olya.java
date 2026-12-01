import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class Olya {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter writer = new PrintWriter(System.out);
        String line = reader.readLine();
        if (line == null) return;

        int testCases = Integer.parseInt(line.trim());
        while (testCases-- > 0) {
            int arrayCount = Integer.parseInt(reader.readLine().trim());
            long globalFirstMin = Long.MAX_VALUE;
            long globalSecondMin = Long.MAX_VALUE;
            long sumOfSecondMins = 0L;

            for (int i = 0; i < arrayCount; i++) {
                int len = Integer.parseInt(reader.readLine().trim());
                StringTokenizer tokens = new StringTokenizer(reader.readLine());

                long firstMin = Long.MAX_VALUE;
                long secondMin = Long.MAX_VALUE;

                for (int j = 0; j < len; j++) {
                    long val = Long.parseLong(tokens.nextToken());
                    if (val < firstMin) {
                        secondMin = firstMin;
                        firstMin = val;
                    } else if (val < secondMin) {
                        secondMin = val;
                    }
                }

                if (firstMin < globalFirstMin) {
                    globalFirstMin = firstMin;
                }
                if (secondMin < globalSecondMin) {
                    globalSecondMin = secondMin;
                }
                sumOfSecondMins += secondMin;
            }

            long maxBeauty = sumOfSecondMins - globalSecondMin + globalFirstMin;
            writer.println(maxBeauty);
        }
        writer.flush();
    }
}
