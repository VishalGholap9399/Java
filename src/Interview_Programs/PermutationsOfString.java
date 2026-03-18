package Interview_Programs;

public class PermutationsOfString {

	public static void main(String[] args) {
		String s = "abc";
		permutetion(s, "");

	}

	public static void permutetion(String Str, String prefix) {
		if (Str.isEmpty()) {
			System.out.println(prefix);
		} else {
			for (int i = 0; i < Str.length(); i++) {
				String rem = Str.substring(0, i) + Str.substring(i + 1);
				permutetion(rem, prefix + Str.charAt(i));
			}
		}

	}

}
