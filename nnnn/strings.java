package nnnn;

public class strings {

	public static void main(String[] args) {
		String s = "my name is naresh";
		String a = "       my name is Naresh  ";
		boolean d = s.contains(a);
		boolean f = s.endsWith("naresh");
		boolean g = s.startsWith("naresh");
		String s1 = s.substring(5,10);
		char s2 = s.charAt(3);
		System.out.println(s2);
		System.out.println(s1);
		System.out.println(f);
		System.out.println(g);
		System.out.println(d);
		System.out.println(s.compareTo(a));
		System.out.println(s.equalsIgnoreCase(a));
		System.out.println(s.indexOf("i"));
		System.out.println(s.length());
		String[] j = s.split(" "); 
		System.out.println(j.length);
		System.out.println(j[0]);
		char[] c = s.toCharArray();
		for(int i=0;i<c.length;i++)
		{
			if(c[i]==' ')
			{
				continue;
			}
			System.out.println(c[i]);
		}
		String k=s.toUpperCase();
		String l = a.toLowerCase();
		String p = a.trim();
		System.out.println(k);
		System.out.println(l);
		System.out.println(p);
		String s6 = "";
		for(int i=s.length()-1;i>=0;i--)
		{
			s6=s6 + s.charAt(i);
		}
        System.out.println(s6);

	}

	

}
