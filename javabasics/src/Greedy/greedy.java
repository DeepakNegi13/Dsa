package Greedy;

import java.util.ArrayList;
import java.util.Arrays;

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


	//leetcode 2224
	public static int strToInt(char ch){
		return ch - '0';
	}
	public static int conTimeToInt(String time){
		//time--> 00:00 (String formate)
		int num = (strToInt(time.charAt(0))*10 + strToInt(time.charAt(1)))*60 + (strToInt(time.charAt(3))*10 + strToInt(time.charAt(4)));
		return num;
	}
	public int convertTime(String current, String correct) {
		int firstTime = conTimeToInt(current);
		int lastTime = conTimeToInt(correct);
		int diff = lastTime - firstTime;
		int op = diff/60;
		diff = diff%60;
		op += diff/15;
		diff = diff%15;
		op += diff/5;
		diff = diff%5;
		op += diff;
		return op;


	}


	//leetcode 455
	public int findContentChildren(int[] g, int[] s) {
		Arrays.sort(g);
		Arrays.sort(s);
		int i = 0;
		int j = 0;
		int child = 0;
		while (i<g.length && j<s.length){
			if(g[i]<=s[j]){
				child++;
				i++;
				j++;
			}else {
				j++;
			}
		}
		return child;
	}

	//leetcode 1217
	public int minCostToMoveChips(int[] position) {
		int odd = 0;
		int even = 0;
		for(int i = 0;i<position.length;i++){
			if(position[i]%2==0) even++;
			else odd++;
		}
		return (odd>even)?even:odd;
	}

	//leetcode 55
	public boolean canJump(int[] nums) {
		int[] dp = new int[nums.length];
		for(int i = 0;i<dp.length;i++){
			dp[i] = 2;
		}
		return jump(nums,0,dp);
	}
	public boolean jump(int[] nums,int i,int[] dp){
		if(i==nums.length-1) return true;
		if(i>=nums.length) return false;
		boolean flag = false;
		for(int j = 1;j<=nums[i] && i+j<dp.length;j++){
			if(dp[i+j]==2){
				boolean temp = flag = flag || jump(nums,i+j,dp);
				if(temp)  return true;
				else dp[i+j] = 0;
			}else  {
				if(dp[i+j]==1) return true;
			}
		}
		return flag;

	}

	//leetcode 45
	public int jump(int[] nums) {
		int n = nums.length;
		return jumps(nums,n-1,n);
	}
	public static int jumps(int[] nums,int i,int n){
		if(i==0) return 0;
		int idx = 0;
		for(int j = 0;j<=i;j++){
			if(nums[j]>=i-j){
				idx = j;
				break;
			}
		}
		if(idx == 0) return 1;
		return 1+ jumps(nums,idx,n);
	}

	//leetcode 376
	public int wiggleMaxLength(int[] nums) {
		int count = 1;
		//true means positive
		int flag = 0;
		for(int i = 1;i<nums.length;i++){
			if(flag == 0){
				if(nums[i]<nums[i-1]){
					flag = -1;
					count++;
				}
				else if(nums[i]>nums[i-1]){
					flag = 1;
					count++;
				}
			}
			else if(flag == 1 && nums[i]<nums[i-1]){
				count++;
				flag = -1;
			}
			else if(flag == -1 && nums[i]>nums[i-1]){
				count++;
				flag = +1;
			}
		}
		return count;
	}

	static void main(String[] args) {
		System.out.println(conTimeToInt("cucu"));


	}
}
