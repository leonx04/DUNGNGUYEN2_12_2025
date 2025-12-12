
import java.util.Scanner;

public class Main {
    static final long MOD = 1000000007;

    static long luyThua(long a, long b) {
        if (b == 0) return 1;

        long t = luyThua(a, b/2);
        long res = (t * t) % MOD;

        if (b % 2 == 1) {
            res = (res * a) % MOD;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        long n = scan.nextLong();
        
        long soLe, soChan;

        if (n % 2 == 1) {
            soLe = (n + 1) / 2;
            soChan = n / 2;
        } else {
            soLe = n / 2;
            soChan = n / 2;
        }
        long ketqua5 = luyThua(5, soLe);

        long ketqua4 = luyThua(4, soChan);

        long ans = (ketqua5 * ketqua4) % MOD;

        System.out.println(ans);

        scan.close();
    }
}
