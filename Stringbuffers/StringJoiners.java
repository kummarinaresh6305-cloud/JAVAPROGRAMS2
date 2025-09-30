package Stringbuffers;
import java.util.*;
public class StringJoiners {
	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<>();
		names.add("CAPTAIN AMERICA");
		names.add("IRON MAN");
		names.add("THOR");
		names.add("HULK");
		names.add("SPIDERMAN");
		StringJoiner sj = new StringJoiner(",","{","}");
		for(String name : names)
		{
			sj.add(name);
		}
		System.out.println(sj);
	}

}
