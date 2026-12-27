package coding;
import java.util.*;
public class MostFrequent {
	public static int mostfrequent(int[] nums) {
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int num: nums) {
			map.put(num, map.getOrDefault(num,0)+1);
		}
		int max=0;
		int result=0;
		for(int key:map.keySet()) {
			if(map.get(key)>max) {
				max=map.get(key);
				result=key;
			}
		}
		return result;
	}
	public static void main(String[] args) {
		int ans=mostfrequent(new int[]{1,1,1,1,1,1,1,1,2,3,2,2,2,2,2,2,3,3,4});
		System.out.println(ans);
	}

}
