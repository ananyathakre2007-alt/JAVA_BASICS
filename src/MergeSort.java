import java.util.*;
public class MergeSort {
   public  static void main(String[] args) {
       int[] arr={2,1,3,4,31,6,5,4,9};
       int[] ans=Merge(arr);//this will create a new array it will not sort the existing array.
       System.out.println(Arrays.toString(arr));


    }

    static int[] Merge(int[] arr){
       if(arr.length==1){
           return arr;
       }

       int mid=arr.length/2;

       int[] left = Merge(Arrays.copyOfRange(arr,0,mid));
       int[] right = Merge(Arrays.copyOfRange(arr,mid,arr.length));

       return merge(left,right);
    }

    static int[] merge(int[] first,int[] second){
       int[] mix = new int[first.length + second.length];
       int i=0;
       int j=0;
       int k=0;

       while(i<first.length && j<second.length){
           if(first[i]<second[j]){
               mix[k]=first[i];
               i++;
           }else{
               mix[k]=second[j];
               j++;
           }
           k++;
        }
       while(i<first.length){
           mix[k]=first[i];
           i++;
           k++;
       }
       while(j<second.length){
           mix[k]=second[j];
           j++;
           k++;
       }
       return mix;
    }
}
