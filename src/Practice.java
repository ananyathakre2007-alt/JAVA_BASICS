import java.util.Arrays;
public class Practice {
// Online Java Compiler (Editor)
// Write and run Java online using this editor.

    class Main {
        public static void main(String[] args) {
            int[] arr={0,1,3,6,7};
            int[] arr2={2,4,8};
            // System.out.println(sec_max(arr));
            // reverse_array(arr);
            // System.out.println(Arrays.toString(arr));
            // zeroes_to_end(arr);
            // zeroes_to_end(arr);
            // missing(arr);
            merge(arr,arr2);


        }
        static int sec_max(int[] arr){
            int max=arr[0];
            int sec_max=arr[0];
            for (int i:arr){
                if (i>=max){
                    sec_max=max;
                    max=i;
                }
                else if(i<max & i>sec_max){
                    sec_max=i;
                }
            }
            return sec_max;
        }

        static void reverse_array(int[] arr){
            int start=0;
            int end=arr.length-1;

            while(start<end){
                int temp = arr[start];
                arr[start]=arr[end];
                arr[end]=temp;

                start++;
                end--;
            }
        }

        static void zeroes_to_end(int[] arr){
            int start=0;
            int end=arr.length -1;

            while(start<end){
                if(arr[start]==0 && arr[end]!=0){
                    swap(arr,start,end);
                    start++;
                    end--;
                }
                else if(arr[start]==0 && arr[end]==0){
                    end--;
                }
                else {
                    start++;
                }
            }
        }
        static void swap(int[] arr,int a,int b){
            int temp=arr[a];
            arr[a]=arr[b];
            arr[b]=temp;
        }

        static void reverse_by_k(int[] arr,int k){
            k=k%arr.length;
            reverse(arr,0,arr.length-1);
            reverse(arr,0,k-1);
            reverse(arr,k,arr.length-1);
        }

        static void reverse(int[] arr,int start,int end){
            while(start<end){
                int temp=arr[start];
                arr[start]=arr[end];
                arr[end]=temp;
                start++;
                end--;

            }
        }
        static void missing(int[] arr){
            int xor=0;

            for(int i=0;i<=arr.length;i++){
                xor=xor^i;
            }
            for(int x:arr){
                xor=xor^x;
            }
            System.out.println(xor);
        }
        static void merge(int[] a,int[]b){
            int i=0;int j=0;int k=0;
            int[] c = new int[a.length+b.length];

            while(i<a.length && j<b.length){
                if(a[i]>b[j]){
                    c[k]=b[j];
                    j++;k++;
                }
                else if(a[i]<b[j]){
                    c[k]=a[i];
                    i++;k++;
                }
                else{
                    c[k]=a[i];
                    k++;i++;
                    c[k]=b[j];
                    k++;j++;
                }
            }
            while(i < a.length) {
                c[k++] = a[i++];
            }
            while(j < b.length) {
                c[k++] = b[j++];
            }
            System.out.println(Arrays.toString(c));
        }
    }



}
