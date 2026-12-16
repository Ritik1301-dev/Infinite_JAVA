package Solution.ArrayLevel2;

import java.util.Arrays;
import java.util.Map;

public class ReplaceElementWithGreatestElementOnRightSide {
//    public static void main(String[] args) {
//        int arr[] = { 17 , 18 , 5 , 4 , 6 ,1};
//
//        for (int i=0;i<arr.length;i++){
// int max = Integer.MIN_VALUE;
//            for (int j=i+1;j<arr.length;j++){
//           if (max < arr[j]){
//               max = arr[j];
//           }
//            }
//            arr[i] = max;
//        }
//        arr[arr.length-1] = -1;
//        System.out.println(Arrays.toString(arr));
//    }

    public static void main(String[] args) {
        int arr[] = {17, 18, 5, 4, 6, 1};
        int max = arr[arr.length - 1];


        for (int i = arr.length - 1; i >= 0; i--) {
            int temp = arr[i];
            arr[i] = max;
            max = Math.max(max, temp);
        }
        arr[arr.length - 1] = -1;
        System.out.println(Arrays.toString(arr));
    }
}