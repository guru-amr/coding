package coding;
import java.util.*;

public class Hashmap {

	public static void main(String[] args) {
		HashMap<Integer, Integer> a= new HashMap<>();
		a.put(1, 100);
		a.put(3, 300);
		a.put(2, 500);
		a.put(1, 100);
		a.put(3, 300);
		a.put(2, 500);
		System.out.println(a);
		HashMap<Integer, String> b=new HashMap<>(Map.of(1,"guru",2,"raja"));
		System.out.println(b);

	}

}
