/*  69. Sqrt(x)
Easy
Topics
premium lock icon
Companies
Hint
Given a non-negative integer x, return the square root of x rounded down to the nearest integer. The returned integer should be non-negative as well.

You must not use any built-in exponent function or operator.

For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.
 

Example 1:

Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.
Example 2:

Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
 

Constraints:

0 <= x <= 231 - 1 */

public class Squareroot{
	
	public static int squareval(int num){
		
		int low = 0;
		int high = num/2;
		
		while(low <= high){
			int mid = low+(high-low)/2;
			int sqt = mid*mid;
			//System.out.println(sqt);
			if(sqt == num){
				return mid;
			}
			else if(sqt < num){
				low = mid+1;
			}
			else{
				high = mid-1;
			}
		}
		
		return high;
		
	}
	
	public static void main(String[] args){
		int num = squareval(17);
		System.out.println(num);
	}
	
}