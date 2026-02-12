/*1)	Two Sum
Given an array of integers nums and an integer target, return the indices of the two numbers such that they add up to the target.
You may assume each input has exactly one solution, and you may not use the same element twice.
Example
Input: nums = [2,7,11,15], target = 9
Output: [0,1]
*/

public class TwoSumBrute
{
	public static void main(String x[])
	{
		int nums[] = {2,8,11,15};
		int target = 9;
		int result[] = findIndices(nums,target);
		if(result.length==0)
		{
			System.out.println("No pair found.");
		}
		else
		{
			System.out.println(result[0] + " " + result[1]);
		}
	}
	public static int[] findIndices(int[] nums, int target)
	{
		int result[] = new int[2];
		for(int i=0;i<nums.length;i++)
		{
			for(int j=(i+1);j<nums.length;j++)
			{
				if(nums[i] + nums[j] == target)
				{
					return new int[]{i,j};
				}
			}
		}
		return new int[0];
	}
}