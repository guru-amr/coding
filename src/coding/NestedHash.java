package coding;
import java.util.*;
public class NestedHash {

	public static void main(String[] args) {
		HashMap<String, HashMap<String, Integer>> students =new HashMap<>();
		HashMap<String, Integer> marks=new HashMap<>();
		marks.put("CS", 100);
		marks.put("OS", 109);
		marks.put("DS", 190);
		students.put("Guru", marks);
		System.out.println(students);

	}

}
