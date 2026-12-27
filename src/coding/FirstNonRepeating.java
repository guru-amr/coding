package coding;
import java.util.*;
public class FirstNonRepeating {
	public static void main(String[] args) {
		String str="aapple";
		Map<Character, Integer> map = new LinkedHashMap<>();
		char[] ch=str.toCharArray();
		for(char key:ch) {
			map.put(key, map.getOrDefault(key,0)+1);
		}
		for(Character set:map.keySet()) {
			if(map.get(set)==1) {
				System.out.println(set);
				return;
			}
		}
		
	}

}
