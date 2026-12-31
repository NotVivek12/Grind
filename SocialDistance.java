// import java.util.*;

// public class SocialDistance {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int t = sc.nextInt();
//         while (t-->0) {
//             int count = 0;
//             int n = sc.nextInt();
//             int k = sc.nextInt();
//             StringBuilder s = new StringBuilder(sc.next());
            
//             int first_one = -1;
//             int last_one = n;
//             for (int i = 0; i < n; ++i) if (s.charAt(i) == '1') last_one = i;
//             for (int i = n-1; i >= 0; --i) if (s.charAt(i) == '1') first_one = i;
            
            
//             List<Integer> ones = new ArrayList<>();
//             if (s.charAt(0) == '0') {
//                 if (first_one > k) {
//                     count++;
//                     s.setCharAt(0, '1');
//                 }
//             }
            
//             if (s.charAt(n-1) == '0') {
//                 if (last_one < n - k) {
//                     count++;
//                     s.setCharAt(n-1, '1');
//                 }
//             }
            
//             for(int i = 0; i < n; i++) {
//                 if (s.charAt(i) == '1') {
//                     ones.add(i);
//                 }
//             }

//             //k = 3 
//             // 0 0 0 0 1
//             // 1 2 3 4 5
//             //k = 3, n = 5
//             // 1 0 0 0 0
//             // 1 2 3 4 5
//             // 5-3 = 2 > 1

//             if (ones.isEmpty()) {
//                 count++;
//                 s.setCharAt(n-1, '1');
//                 ones.add(n-1);
//             }

//             int onesi = ones.size()-1;
//             int prev = 0;
//             int curri = 0;
//             for(int i = onesi; i >= 0; i--) {
//                 // if(s.charAt(i) == '1') {
//                 //     curr = i;
//                 //     if(prev != 0) {
//                 //         if (prev - (k+1) >= curr + (k+1)) {
//                 //             count++;
//                 //         }
//                 //     }
//                 //     prev = curr;
//                 // }
//                 if(i-1 >= 0) prev = ones.get(i-1);
//                 if (prev + k <= ones.get(i) - k && i-k >= 0) {
//                     curri = i-k;
//                     s.setCharAt(curri, '1');
//                     count++;
//                     i = curri+1;
//                 }
//             }
//             System.out.println("output");
//             System.out.println(count);
//         }
//     }
// }


import java.util.*;

public class SocialDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();

            int[] next = new int[n];
            int last = n + k;

            for (int i = n - 1; i >= 0; i--) {
                if (s.charAt(i) == '1') {
                    last = i;
                }
                next[i] = last;
            }

            int prev = -k - 1;
            int count = 0;

            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    prev = i;
                } else if (i - prev > k && next[i] - i > k) {
                    count++;
                    prev = i;
                }
            }

            System.out.println(count);
        }
    }
}