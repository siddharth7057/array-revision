/*3️) Contains Duplicate
Given an integer array nums, return true if any value appears at least twice.
Example
Input: [1,2,3,1] → true
Input: [1,2,3,4] → false
*/

import java.util.Scanner;
public class ContainsDuplicateBrute
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter array size.");
		int size = sc.nextInt();

		//array declaration and memory allocation.
		int[] arr = new int[size];
		
		System.out.println("Enter " + size + " elements in the array.");
		for(int i=0;i<arr.length;i++)
		{
			arr[i] = sc.nextInt();
		}
		
		boolean result = checkDuplicates(arr);
		System.out.println(result);
		

	}
	
	public static boolean checkDuplicates(int[] arr)
	{
		for(int i=0;i<arr.length;i++)
		{
			for(int j=(i+1);j<arr.length;j++)
			{
				if(arr[i] == arr[j])
				{
					return true;
				}
			}
		}
		return false;
	}
}