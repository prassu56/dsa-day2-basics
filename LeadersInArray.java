public class LeadersInArray {
    public static void main(String[] args) {
        int[] arr = {19,10,12,6,4,3,9,4,5,3};

        int maxRight = arr[arr.length - 1];

        // last element is always a leader
        System.out.print(maxRight + " ");

        // check from right side
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] > maxRight) {
                maxRight = arr[i];
                System.out.print(maxRight + " ");
            }
        }
    }
}
