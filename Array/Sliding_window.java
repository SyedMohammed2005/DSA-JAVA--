import java.util.*;
import java.lang.*;
import java.io.*;

class CodeJ
{
    public static void main (String[] args) throws java.lang.Exception
    {

        int[] nums = {1, 3, 2, 6, 4, 5};
        int k = 3;

        int windowSum = 0;

        // Calculate first window
        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }
        System.out.println(windowSum);

        // Slide the window
        for (int i = k; i < nums.length; i++) {
            windowSum = windowSum - nums[i-k] + nums[i];
            System.out.println(windowSum);
        }

    }
}
