public class Find_two_numbers_whose_sum_equals_a_target {
    public static void main(String[] args) {
        int arr[] = {2,7,11,15};
        int t = 9;
        for(int i=0; i<arr.length; i++){
            for(int j=1; j<arr.length; j++){
                int ans = arr[i] + arr[j];
                if (ans == t) {
                    System.out.println(arr[i] + " " + arr[j]);
                }
                break;
            }
        }
    }
}
