package Interview_Programs;

public class ReverseEveryWordInString {

	public static void main(String[] args) {

		String a = "my name is vishal";
		String[] s = a.split(" ");
		String RevString = "";
		for (int i = 0; i < s.length; i++) {
			String w = s[i];
			String RevWord = "";
			for (int j = 0; j < w.length(); j++) {
				RevWord = w.charAt(j) + RevWord;
			}

			RevString = RevString + RevWord + " ";
		}
		System.out.println(RevString);

	}

}
