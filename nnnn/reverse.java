package nnnn;

public class reverse {

	public static void main(String[] args) {
		StringBuilder sc = new StringBuilder("java");
		sc.append(" hi");
		System.out.println(sc);
		sc.insert(5, "programming ");
		System.out.println(sc);
		System.out.println(sc.replace(5, 16, "hahahahah"));
		System.out.println(sc);
		System.out.println(sc.delete(5, 11));
		String s = sc.toString();
		System.out.println(s);
	}

}
