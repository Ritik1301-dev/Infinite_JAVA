package Solution.ArrayLevel2;

import java.util.Arrays;
import java.util.Map;

public class SquaresOfASortedArray {
//    public static void main(String[] args) {
//        int arr[] = {-4,-1,0,3,10};
//        for (int i=0;i<arr.length;i++){
//            arr[i] = arr[i]*arr[i];
//        }
//        Arrays.sort(arr);
//        System.out.println(Arrays.toString(arr));
//    }

    public static void main(String[] args) {
        int arr[] = {-4 , -1 , 0 , 3 , 10};
        int temp[] = new int[arr.length];
        int i=0 ;
        int j , k ;
        j=k=arr.length-1;

        while (k>=0){
            if (Math.abs(arr[i]) > Math.abs(arr[j])){
                temp[k--] = arr[i]*arr[i++];
            }else {
                temp[k--] = arr[j]*arr[j--];
            }
        }
        System.out.println(Arrays.toString(temp));
    }
}
