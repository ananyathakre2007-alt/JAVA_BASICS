public class Bitwise_Operators {
    public static void main() {
        //even and odd
//        int n=10;
//        if((n&1)==1){
//            System.out.println("Odd");
//        }
//        else{
//            System.out.println("even");
//        }

        //find unique element
//        int[] arr ={1,2,1,3,2,4,5,4,5,6,6,7,8,8,7};
//        int ans=0;
//
//        for(int n:arr){
//            ans=ans^n;
//        }
//        System.out.println(ans);

        //find the i'th bit
        int n=100;
        int i=0;

        System.out.println(n&(1<<i-1));

    }
}
