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
//        int n=100;
//        int i=0;
//
//        System.out.println(n&(1<<i-1));

        //Unique num 2
//        int[] nums = {2, 2, 6, 2, 7, 7, 8, 7, 8, 8};
//        int ans = 0;
//
//        for (int bit = 0; bit < 32; bit++) {
//            int count = 0;
//
//            for (int num : nums) {
//                if ((num & (1 << bit) )!= 0) {
//                    count++;
//                }
//            }
//
//            if (count % 3 != 0) {
//                ans = ans | (1 << bit);
//            }
//        }
//        System.out.println(ans);

        //Magic num
//
//        int ans=1;
//        int n=6;
//        int base=5;
//        while(n>0){
//            int last=n&1;
//            ans=base*last;
//            n=n>>1;
//            base=base*5;
//        }
//        System.out.println(ans);

        //power of 2
//        int n=4;
//        if((n&(n-1))==0){
//            System.out.println("Power of 2");
//        }else{
//            System.out.println("not power of 2");
//        }
        //OR

        int n=6;
        int count=0;
        while(n>0){
            int last=n&(1);
            if(last==1){
                count+=1;
            }
            n=n>>1;

        }
        if(count==1){
            System.out.println(" Power of 2");
        }
        else{
            System.out.println("not Power of 2");
        }
    }
}