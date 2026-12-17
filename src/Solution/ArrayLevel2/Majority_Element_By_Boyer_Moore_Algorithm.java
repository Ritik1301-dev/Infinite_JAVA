package Solution.ArrayLevel2;

public class Majority_Element_By_Boyer_Moore_Algorithm {
    public static void main(String[] args) {
        int arr[] = {2,2,1,1,1,2,2};
        int ans = arr[0], count = 0;

        for (int i=0;i<arr.length;i++){
            if (count ==0){
                ans = arr[i];
                count = 1;
            }
            else if (arr[i] == ans ) count++;
            else count--;
        }
        System.out.println(ans);
    }
}
