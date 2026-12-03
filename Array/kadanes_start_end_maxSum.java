import java.util.*;
import java.lang.*;
import java.io.*;

class CodeJ
{
    public static void main (String[] args) throws java.lang.Exception
    {
        // public static void main(String[] args) {

            int[] nums = {-2, 4, -1, 2, -5};

            int currentSum = nums[0];
            int maxSum = nums[0];

            int start = 0;
            int end = 0;
            int tempStart = 0;

            for (int i = 1; i < nums.length; i++) {

                if (nums[i] > currentSum + nums[i]) {
                    currentSum = nums[i];
                    tempStart = i;
                } else {
                    currentSum = currentSum + nums[i];
                }

                if (currentSum > maxSum) {
                    maxSum = currentSum;
                    start = tempStart;
                    end = i;
                }
            }

            System.out.println("Maximum sum: " + maxSum);
            System.out.println("Start index: " + start);
            System.out.println("End index: " + end);

            System.out.print("Subarray: ");
            for (int i = start; i <= end; i++) {
                System.out.print(nums[i] + " ");
            }
        }

    }
