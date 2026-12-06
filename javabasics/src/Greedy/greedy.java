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
	static void main(String[] args) {

	}
}
