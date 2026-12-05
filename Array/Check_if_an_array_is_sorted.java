public class Check_if_an_array_is_sorted {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};
        int flag = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println("Array is sorted");
        }
        else {
            System.out.println("Array is not sorted");
        }
    }
}
