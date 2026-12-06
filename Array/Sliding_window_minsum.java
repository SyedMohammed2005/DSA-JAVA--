import java.util.*;
import java.lang.*;
import java.io.*;

class CodeJ
{
    public static void main (String[] args) throws java.lang.Exception
    {
        int[] nums = {4, 2, 10, 3, 8, 1, 6};
        int k = 3;

        int windowSum = 0;

        // Calculate first window
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int minSum = windowSum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {

            windowSum = windowSum - nums[i-k] + nums[i];

            minSum = Math.min(minSum, windowSum);
        }

        System.out.println(minSum);

    }
}
