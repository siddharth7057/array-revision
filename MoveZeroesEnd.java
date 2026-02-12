/*5️) Move Zeroes
Move all zeros in the array to the end while maintaining the order of non-zero elements.
Example
Input: [0,1,0,3,12]
Output: [1,3,12,0,0]
*/

public class MoveZeroesEnd
{
	public static void main(String x[])
	{
		int[] arr = {0,1,0,3,12};
		int i=0;
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]!=0)
			{
				int temp = arr[j];
				arr[j] = arr[i];
				arr[i] = temp;
				i++;
			}
		}
		
		//display the array
		for(int k=0;k<arr.length;k++)
		{
			System.out.print(arr[k] + " " );
		}
	}
}