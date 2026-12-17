package Solution.ArrayLevel2;

public class MaximunSubarray_By_Kadanes_Algorithm {


    // Brute Force Approach

//    public static void main(String[] args) {
//        int arr[] = {-2,1,-3,4,-1,2,1,-5,4};
//        int max =0;
//        for (int i=0;i<arr.length;i++){
//            int sum =0;
//            for (int j=i;j<arr.length;j++){
//                 sum += arr[j];
//                 max = Math.max(max , sum );
//            }
//        }
//        System.out.println(max);
//    }



     //  optimal solution by kadane's algorithm
    public static void main(String[] args) {
        int arr[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int sum = 0;
        int max = 0;
    for (int i=0;i<arr.length;i++){
        sum += arr[i];
        max = Math.max(max , sum);

        if (sum < 0){
            sum = 0;
        }
    }
        System.out.println(max);
    }
}
