package Stringbuffers;

import java.util.ArrayList;
import java.util.StringJoiner;
public class StringJoinerMerge {
	public static void main(String[] args) {
		StringJoiner sj1 = new StringJoiner("-","{","}");
		sj1.add("CAPTAIN_AMERICA");
		sj1.add("IRON_MAN");
		sj1.add("THOR");
		StringJoiner sj2 = new StringJoiner("-","{","}");
		sj2.add("BAT_MAN");
		sj2.add("SUPER_MAN");
		sj2.add("FLASH");
		StringJoiner sj3 = new StringJoiner("-","{","}");
		sj3.merge(sj1);
		sj3.merge(sj2);
		StringJoiner sj4 = new StringJoiner("-","{","}");
		sj4.merge(sj2);
		sj4.merge(sj1);
		System.out.println(sj3);
		System.out.println(sj4);
	}
}
