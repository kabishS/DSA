public class Find_the_second_largest_element {
    public static void main(String[] args) {

        int arr[] = {10, 25, 7, 42, 18};
        int f = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (f < arr[i]) {
                f = arr[i];  //42
            }
        }

        int s = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < f && arr[i] > s) {
                s = arr[i];
            }
        }

        System.out.println("Largest: " + f);
        System.out.println("Second Largest: " + s);
    }
}
