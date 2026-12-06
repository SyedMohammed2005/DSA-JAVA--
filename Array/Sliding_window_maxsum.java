import java.util.*;
import java.lang.*;
import java.io.*;

class CodeJ
{
	public static void main (String[] args) throws java.lang.Exception
	{
		int[] nums = {1, 3, 2, 6, 4, 5};
        int k = 3;

        // Calculate first window
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        // Initially, first window is maximum
        int maxSum = windowSum;

        // Slide the window
        for (int i = k; i < nums.length; i++) {

            windowSum = windowSum - nums[i-k] + nums[i];

            maxSum = Math.max(maxSum, windowSum);
        }

        System.out.println(maxSum);

	}
}