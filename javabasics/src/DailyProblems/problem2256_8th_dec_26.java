package DailyProblems;

public class problem2256_8th_dec_26 {
	public int minimumAverageDifference(int[] nums) {
		int n = nums.length;

		//avg of all the element from left
		long[] avg = new long[n+1];
		avg[0] = 0;
		for(int i = 1;i<n+1;i++) avg[i] = avg[i-1] + nums[i-1];
		for(int i = 1;i<n+1;i++) avg[i] = (avg[i]/(i));


		//avg of all the  element from right
		long[] avgLst = new long[n+1];
		avgLst[0] = 0;
		for(int i = 1;i<n+1;i++) avgLst[i] = avgLst[i-1] + nums[n-i];
		for(int i = 1;i<n+1;i++) avgLst[i] = (avgLst[i]/i);

		//diff of all the first and last avg element
		long[] diff = new long[n];
		for(int i = 0;i<n;i++){
			diff[i] = Math.abs(avg[i+1]-avgLst[n-i-1]);
		}

		//find min idx;
		int idx = 0;
		for(int i = 0;i<n;i++){
			if(diff[idx]>diff[i]) idx = i;
		}
		return idx;
	}public static void main(String[] args) {
		problem2256_8th_dec_26 sol = new problem2256_8th_dec_26();

		// Test 1: Standard example from LeetCode
		runTest(sol, new int[]{2, 5, 3, 9, 5, 3}, 3, "Standard example");

		// Test 2: Single element (right side has 0 elements -> avg 0)
		runTest(sol, new int[]{0}, 0, "Single element zero");
		runTest(sol, new int[]{100}, 0, "Single non-zero element");

		// Test 3: Tie-breaking (return smallest index)
		runTest(sol, new int[]{1, 1, 1, 1}, 0, "All equal - tie at index 0");

		// Test 4: All zeros
		runTest(sol, new int[]{0, 0, 0}, 0, "All zeros");
	}

	private static void runTest(problem2256_8th_dec_26 sol, int[] nums, int expected, String label) {
		int actual = sol.minimumAverageDifference(nums);
		String status = (actual == expected) ? "PASS" : "FAIL";
		System.out.printf("[%s] %s -> expected: %d, got: %d%n", status, label, expected, actual);
	}
}
