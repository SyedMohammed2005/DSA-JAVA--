import java.util.*;
import java.lang.*;
import java.io.*;

class CodeJ
{
	public static void main (String[] args) throws java.lang.Exception
	{
		int []nums={1,2,3,4,5,6};
		int target=3;
		 int left =0;
        int right=nums.length-1;
        while(left<=right){
            int mid=left+(right-left)/2;
            if(nums[mid]==target){
                System.out.println(mid);
				break;
            }
            else if(nums[mid]<target){
                left= mid+1;
            }
            else{
                right=mid-1;
            }
        }
        System.out.println("-1");

	}
}