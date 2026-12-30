package dec302026;

public class JumpGame {
    static void main(String[] args) {
        int[] nums = {1, 1, 2, 5, 2, 1, 0, 0, 1, 3};

        int finalPosition = nums.length - 1;

        for (int i = nums.length - 2; i >= 0; i--) {

            if (i + nums[i] >= finalPosition) {
                finalPosition = i;
            }
        }

        if (finalPosition == 0) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
