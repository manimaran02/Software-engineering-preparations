//74. Search a 2D Matrix

//You are given an m x n integer matrix matrix with the following two properties:

//Each row is sorted in non-decreasing order.
//The first integer of each row is greater than the last integer of the previous row.
//Given an integer target, return true if target is in matrix or false otherwise.

//You must write a solution in O(log(m * n)) time complexity.

//Example 1:


//Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
//Output: true
//Example 2:


//Input: matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
//Output: false
 

//Constraints:

//m == matrix.length
//n == matrix[i].length
//1 <= m, n <= 100
//-104 <= matrix[i][j], target <= 104

public class Search2DMatrix{
	public static boolean searchValue(int[][] nums,int target){
		int n = nums.length;
		int m = nums[0].length;
		int low = 0;
		int high = n*m-1;;
		while(low <= high){
			int mid = low + (high-low)/2;
			int i = mid/m;
			int j = mid%m;
			
			if(nums[i][j] == target){
				return true;
			}
			else if(nums[i][j] < target){
				low = mid+1;
			}
			else{
				high = mid-1;
			}
		}
		
		return false;
	}
	
	public static void main(String[] args){
	int[][] nums = {{1,3,5,7},{10,11,16,20},{23,30,34,60}};
	
	int target = 13;
	System.out.println(searchValue(nums,target));
	
	}
}