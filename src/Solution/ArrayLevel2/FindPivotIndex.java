
public class FindPivotIndex {
//    public static void main(String[] args) {
//        int arr[] = {1, 7, 3, 6, 5, 6};
//
//        boolean found = false;
//
//        for (int i = 0; i < arr.length; i++) {
//            int left = 0, right = 0;
//            int j = i - 1, k = i + 1;
//
//            while (j >= 0) {
//                left += arr[j];
//                j--;
//            }
//
//            while (k < arr.length) {
//                right += arr[k];
//                k++;
//            }
//
//            if (left == right) {
//                System.out.println(arr[i]);
//                found = true;
//                break;
//            }
//        }
//
//        if (!found) {
//            System.out.println(-1);
//        }
//    }


    public static void main(String[] args) {
        int arr[] = {1, 7, 3, 6, 5, 6};
        int x = 0, y = 0;
        boolean found = false;

        // Calculate total sum
        for (int i = 0; i < arr.length; i++) {
            x += arr[i];
        }

        // Find pivot index
        for (int i = 0; i < arr.length; i++) {
            if (y == x - y - arr[i]) {
                System.out.println(i);
                found = true;
                break;
            }
            y += arr[i];
        }

        if (!found) {
            System.out.println(-1);
        }
    }
}
