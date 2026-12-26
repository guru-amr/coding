package coding;
import java.util.*;

public class duplicate {
	public static void main(String[] args) {
		int[] arr= {1,2,4,3,5,5,6,6,4};
		HashMap<Integer, Integer> map=new HashMap<>();
		for(int num:arr) {
			map.put(num, map.getOrDefault(num, 0)+1);
		}
		for(int key: map.keySet()) {
			if(map.get(key)>1) {
				System.out.println(key);
			}
		}
	}
}

//remember : if it is need to store the duplicate, use hashmap otherwise use hashset