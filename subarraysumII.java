import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

public class subarraysumII {
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        long x = Long.parseLong(st.nextToken());
        st = new StringTokenizer(br.readLine());
        HashMap<Long, Long> map = new HashMap<>(n);
        map.put(0L, 1L);

        long sum = 0;
        long count = 0;
    //2 -1 3 5 -2
    //2 1 4 9 7
    //5
    //

        for (int i = 0; i< n; i++) {
            sum += Long.parseLong(st.nextToken());
            // System.out.println(sum);
            count += map.getOrDefault(sum - x, 0L);
            // System.out.println(count);
            map.put(sum, map.getOrDefault(sum, 0L) + 1);
        }
        System.out.println(count);
    }
}
