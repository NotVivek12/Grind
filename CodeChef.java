import java.util.Scanner;

public class CodeChef {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t--> 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int n = a + b;
            StringBuilder sb = new StringBuilder(sc.next());
            int left = 0;
            int right = n - 1;
            boolean breaked = false;

            for (int i = 0; i < n; ++i) {
                if (sb.charAt(i) == '0') a--;
                else if (sb.charAt(i) == '1') b--;
            }

            while (left < right) {
                if (sb.charAt(left) == '?' && sb.charAt(right) == '?') {

                }
                else if (sb.charAt(left) == '?') {
                    sb.setCharAt(left, sb.charAt(right));
                    if (sb.charAt(right) == '0') {
                        a--;
                    } else {
                        b--;
                    }
                }
                else if (sb.charAt(right) == '?') {
                    sb.setCharAt(right, sb.charAt(left));
                    if (sb.charAt(left) == '0') a--;
                    else b--;
                }
                else {
                    if (sb.charAt(left) != sb.charAt(right)) {
                        System.out.println("-1");
                        breaked = true;
                        break;
                    }
                }
                left++;
                right--;
            }

            
            if (breaked) continue;

            left = 0; right = n-1;
            while(left <= right) {
                if (left == right) {
                    if (sb.charAt(left) == '?') {
                        if (a == 1) {
                            sb.setCharAt(left, '0');
                            a--;
                        } else if (b == 1) {
                            sb.setCharAt(left, '1');
                            b--;
                        } else {
                            breaked = true;
                            break;
                        }
                    }
                }
                else if (sb.charAt(left) ==  '?' && sb.charAt(right) == '?') {
                    if (a >= 2) {
                        sb.setCharAt(left, '0');
                        sb.setCharAt(right, '0');
                        a -= 2;
                    } else if (b >= 2) {
                        sb.setCharAt(left, '1');
                        sb.setCharAt(right, '1');
                        b -= 2;
                    } else {
                        breaked = true;
                        break;
                    }
                }
                left++;
                right--;
            }


            if (breaked || a != 0 || b != 0) {
                System.out.println(-1);
            } else {
                System.out.println(sb);
            }
        }
    }
}