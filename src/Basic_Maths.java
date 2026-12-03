public class Basic_Maths {
    public static void main(String[] args) {
//        int n=40;
//        for(int i=0;i<=n;i++){
//            if(isPrime(i)){
//                System.out.println((i));
//            }
        int n = 40;
//        boolean[] primes = new boolean[n + 1];
//        seive_of_Eretosthenes(n, primes);
//
//        System.out.println(SqrtBinary(40,3));
        factors(30);
    }


    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }
            c++;
        }
        return true;
    }

    static void seive_of_Eretosthenes(int n, boolean[] arr) {

        for (int i = 2; i * i <= n; i++) {
            if (!arr[i]) {
                for (int j = i * 2; j <= n; j += i) {
                    arr[j] = true;
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            if (!arr[i]) {
                System.out.println(i);
            }
        }
    }

    static double SqrtBinary(int n,int p){
        int start=0;
        int end = n;
        double root=0;

        while(start<=end) {
            int mid = (start + end) / 2;
            if (mid * mid == n) {
                return mid;
            }
            if (mid * mid < n) {
                start = mid + 1;
                root=mid;
            }
            if (mid * mid > n) {
                end = mid - 1;
            }
        }
        double incr=0.1;
        for(int i=0;i<p;i++){
            while(root*root<=n){
                root+=incr;
            }
            root-=incr;
            incr/=10;
        }
        return root;
    }

    static void factors(int n){
        for(int i=1;i<Math.sqrt(n);i++){
            if(n%i==0){
                if(i == n/i){
                    System.out.println(i);
                }
                System.out.println(i +" "+n/i);
            }
        }
    }
}
