package stringpack;

public class Stringexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "Sandra";
		System.out.println(s);
		String s1=new String("Hello World");
		System.out.println(s1);
		//Char to return character in the string at index position
		System.out.println(s.charAt(5));
		//lenth to return size of the string
		System.out.println(s.length());
		//Concat to add two strings
		System.out.println(s.concat(s1));
		//Contains to check weather a character/word is present in the string
		System.out.println(s.contains("you"));
		//Contains to check weather a character/word is present in the string
		System.out.println(s1.contains(s));
		System.out.println(s.contains("San"));
		//to uppercase
		System.out.println(s.toUpperCase());
		//to lowercase
		System.out.println(s.toLowerCase());
		//equal to compare if 2 strings are equal
		System.out.println(s.equals(s1));
		String a="java";
		String b="java";
		String c="Java";
		System.out.println(a.equals(b));
		System.out.println(a.equals(c));
		//Equals ignore case
		System.out.println(a.equalsIgnoreCase(c));
		String d= new String("java");
		System.out.println(a.equals(d));
		System.out.println(a==c);
		//equal operator = check content
		//equal method= check for memory location
		System.out.println(a==b);
		//isEmpty- to check weather the string is empty or not
		System.out.println(a.isEmpty());
		String e="";
		System.out.println(e.isEmpty());
		//valueOf - Convert any data type to string
		int f= 25;
		System.out.println(String.valueOf(f));
	}

}
