import java.util.Arrays;
public class Recursion {
    static void main() {
//        print(1);
//        System.out.println(Fibonacci(4));
        int[] arr = {1,6,2,4,3,0,41,2};
//        System.out.println(binary(arr,3,0,arr.length-1));
//        System.out.println(sumofdigits(12345,0));
//        System.out.println(sumofn(0,7));
//        System.out.println(prodofdigits(1,1234));
//        System.out.println(reverseofnum(0,12345));
//        System.out.println(ReverseofString("abcd",0));
//        System.out.println(numofzero(10110000));
//        System.out.println(firstocc(arr,2,0));
//        System.out.println(LengthOfString("Ananyas",0));
//        System.out.println(Arrays.toString(MinAndMax(arr,arr[0],arr[0],1)))
//        Triangle2(4,0,0);
//        BubbleSort(arr,0,0);
//        System.out.println(Arrays.toString(arr));
        Selection(arr,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }

    static void print(int n) {
        if (n == 5) {
            System.out.println(5);
            return;
        }
        System.out.println(n);
        print(n + 1);
    }

    static int Fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return (Fibonacci(n - 1) + Fibonacci(n - 2));
    }

    static int binary(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }
        int m = s + (e - s) / 2;
        if (arr[m] == target) {
            return m;
        }
        if (arr[m] > target) {
            return binary(arr, target, s,m+1);
        }
        return binary(arr, target, m-1, e);
    }

    static int sumofdigits(int n,int s){
        if(n==0){
            return s;
        }
        s=s+n%10;
        return sumofdigits(n/10,s);
    }


    static int sumofn(int a,int n){
        if(n==a){
            return a;
        }
        return a+sumofn(a+1,n);

    }

    static int prodofdigits(int p,int n){
        if(n==0){
            return p;
        }
       p=p*(n%10);
       return prodofdigits(p,n/10);
    }

    static int reverseofnum(int s,int n){
        if(n==0){
            return s;
        }
        s=(s*10)+(n%10);
        return reverseofnum(s,n/10);
    }

    static String ReverseofString(String s ,int i){
        if(i==s.length()-1){
            return String.valueOf(s.charAt(i));
        }
        return ReverseofString(s,i+1)+(String.valueOf(s.charAt(i)));

    }

    static boolean IsPalindrome(String p,int s,int e){
        if(s>e){
            return true;
        }
        if(p.charAt(s)!=p.charAt(e)){
            return false;
        }
        return IsPalindrome(p,s+1,e-1);
    }

    static int numofzero(int n){
        if(n==0){
            return 0;
        }
        int c = (n%10)==0?1:0;
        return numofzero(n/10)+c;
    }

    static int firstocc(int[] arr,int target,int i) {
        if (i == arr.length ) {
            return -1;
        }
        if (arr[i] == target) {
            return i;
        }
        return firstocc(arr, target, i + 1);
    }

    static int lastocc(int[] arr,int target,int i){
        if (i == arr.length ) {
            return -1;
        }

        int ans =  lastocc(arr, target, i + 1);

        if(ans==-1){
            return -1;
        }

        if (arr[i] == target) {
            return i;
        }
        return -1;

    }

    static int LengthOfString(String str,int count){
        try{
            str.charAt(count);
            return LengthOfString(str,count+1);
        }catch(IndexOutOfBoundsException e){
            return count;

        }
    }

    static int[] MinAndMax(int[] arr,int min,int max,int i){
        if(i==arr.length){
            return new int[] {min,max};
        }
        if(arr[i]>max){
            max=arr[i];
        }
        if(arr[i]<min){
            min=arr[i];
        }
        return MinAndMax(arr,min,max,i+1);
    }

    static void Triangle(int n,int i,int j){
        if(i==n){
            return;
        }
        if(j<n-i){
            System.out.print("*");
            Triangle(n,i,j+1);
        }else{
            System.out.println();
            Triangle(n,i+1,0);
        }
    }

    static void Triangle2(int n,int i,int j){
        if(i==n){
            return;
        }
        if(j<n-i){

            Triangle2(n,i,j+1);
            System.out.print("*");
        }else{

            Triangle2(n,i+1,0);
            System.out.println();
        }
    }

    static void BubbleSort(int[] arr,int i,int j){
        if(i==arr.length-1){
            return;
        }
        if(j<arr.length-1-i) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
            BubbleSort(arr, i, j + 1);
        }
            else{
                BubbleSort(arr,i+1,0);
            }
        }

    static int getMax(int[] arr, int s, int last) {
        int max = s;

        if (s == last) {
            return max;
        }

        int ans = getMax(arr, s + 1, last);

        if (arr[ans] > arr[max]) {
            max = ans;
        }

        return max;
    }
    static void Selection(int[] arr, int last) {
        if (last == 0) {
            return;
        }

        int max = getMax(arr, 0, last);

        int temp = arr[max];
        arr[max] = arr[last];
        arr[last] = temp;

        Selection(arr, last - 1);
    }
    }



