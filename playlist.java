
import java.util.HashSet;
import java.util.Scanner;

public class playlist {
    public static void main(String[] args) {
        HashSet<Integer> list = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        int n =  sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int left = 0;
        int max = 0;

        for (int i = 0; i < n; i++) {
            while(list.contains(arr[i])) {
                list.remove(arr[i]);
                left++;
            }
            list.add(arr[i]);
            max = Math.max(max, i - left + 1);
        }

        System.out.println(max);
    }
}
