
public class EquilibriumIndex {
    public static void main(String[] args) {

        int[] arr = {1, 7, 3, 6, 5, 6};

        int totalSum = 0;
        int leftSum = 0;
        int index = -1;

        for (int num : arr) {
            totalSum += num;
        }

        for (int i = 0; i < arr.length; i++) {

            totalSum -= arr[i];

            if (leftSum == totalSum) {
                index = i;
                break;
            }

            leftSum += arr[i];
        }

        System.out.println("Equilibrium Index: " + index);
    }
}
