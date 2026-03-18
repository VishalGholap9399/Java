package Interview_Programs;

public class SwapLowerCaseToUpperVS {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "VishalGholap";
		StringBuffer sb = new StringBuffer();
		for (char x : a.toCharArray()) {
			if (x > 65 && x < 90) {
				x = Character.toLowerCase(x);
			} else {
				x = Character.toUpperCase(x);
			}
			sb.append(x);
			System.out.println(x);
		}
		System.out.println(sb);

	}

}
