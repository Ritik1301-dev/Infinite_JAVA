package Solution.hashMap;

import java.util.HashMap;

public class MostFrequentEvenElement {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 1, 3, 2, 4, 4, 5, 6, 3, 3, 3};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i]%2==0) {
                if (map.containsKey(arr[i])) {
                    map.put(arr[i], map.get(arr[i]) + 1);
                } else {
                    map.put(arr[i], 1);
                }
            }
        }
        int mostFreq = 0 , ans= -1;

        for (int ele : map.keySet()){
            if (map.get(ele) > mostFreq){
                mostFreq = map.get(ele);
                ans = ele;
            }else if (map.get(ele) == mostFreq){
                ans = Math.min(ele , ans);
            }
        }
        System.out.println(ans);
    }
}
