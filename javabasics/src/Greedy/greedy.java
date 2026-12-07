package Greedy;

import java.util.ArrayList;

public class greedy {


	public static int maximum69Number (int num) {
		ArrayList<Integer> arr = new ArrayList<>();
		int temp = num;
		while (temp>0) {
			arr.addFirst(temp % 10);
			temp /= 10;
		}
		for(int i = 0;i<arr.size();i++){
			if(arr.get(i)==6){
				arr.set(i,9);
				break;
			}
		}
		temp = 0;
		for(int i = 0;i<arr.size();i++){
			temp = temp*10 + arr.get(i);
		}
		return temp;
	}
	//leetcode 2656 (good solution)
	public int maximizeSum(int[] nums, int k) {
		int score = 0;
		int idx = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > nums[idx])
				idx = i;
		}
		for (int i = 0; i < k; i++) {
			score += nums[idx] + i;
		}
		nums[idx] += k;
		return score;
	}
	//leetcode 2656 (optimized solution)
	public int maximizeSum2(int[] nums, int k) {
		int score = 0;
		int idx = 0;
		for (int i = 0; i < nums.length; i++) {
			if (nums[i] > nums[idx])
				idx = i;
		}
		score += k*nums[idx] + (k-1)*k/2;
		nums[idx] += k;
		return score;
	}

	//leetcode 1974
	private int precedence(char c1) {
		return (int) (c1) - 97;
	}
	public int minTimeToType(String word) {
		int ans = 0;
		int j = precedence('a');
		for(int i = 0;i<word.length();i++){
			ans += 1 + Math.min(Math.abs(precedence(word.charAt(i))-j),26-Math.abs(precedence(word.charAt(i))-j));
			j = precedence(word.charAt(i));
		}
		return ans;
	}

	//leetcode 1827
	public int minOperations(int[] nums) {
		int operation = 0;
		for(int i = 1;i<nums.length;i++){
			if(nums[i]<=nums[i-1]){
				operation += nums[i-1] - nums[i] + 1;
				nums[i] = nums[i-1] + 1;
			}
		}
		return operation;
	}
	static void main(String[] args) {

	}
}
