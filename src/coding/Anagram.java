package coding;

import java.util.HashMap;

public class Anagram {

	public static void main(String[] args) {
		String s1="guruu";
		String s2="rugu";
		if(s1.length()!=s2.length()) {
			System.out.println("not anagram");
			return;
		}
		HashMap<Character, Integer> map=new HashMap<>();
		for(char ch:s1.toCharArray()) {
			map.put(ch, map.getOrDefault(ch,0)+1);
		}
		for(char ch:s2.toCharArray()) {
			if(!map.containsKey(ch)) {
				System.out.println("nott anagram");
				return;
			}
			map.put(ch, map.get(ch)-1);
			if(map.get(ch)==0) {
				map.remove(ch);
			}
		}
		if(map.isEmpty()) {
			System.out.println("anagram");
		}

	}

}
