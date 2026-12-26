package coding;
import java.util.*;

public class char_frequency {
	public static void main(String[] args) {
		String str="banana";
		HashMap<Character,Integer> map=new HashMap<>();
		char[] chararray=str.toCharArray();
		for(char single:chararray) {
			if(map.containsKey(single)) {
				map.put(single,map.get(single)+1);
				
			}
			else {
				map.put(single,1);
			}
		}
		System.out.println(map);
		for(Map.Entry<Character, Integer> entry: map.entrySet()) {
			System.out.println(entry.getKey()+"="+entry.getValue());
		}
		
	}
}
