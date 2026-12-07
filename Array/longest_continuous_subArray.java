
class CodeJ {
    public static void main(String[] args) {

        int[] nums = {1, 2, 1, 0, 1, 1, 0};
        int target = 4;

        int left = 0;
        int sum = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; right++) {

            // Expand the window
            sum += nums[right];

            // Shrink while sum exceeds target
            while (sum > target) {
                sum -= nums[left];
                left++;
            }

            // Calculate the valid window length
            int currentLength = right - left + 1;

            maxLength = Math.max(maxLength, currentLength);
        }

        System.out.println(maxLength);
    }
}
