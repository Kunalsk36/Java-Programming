package stringprogram;

public class SubStringProgram {

	public static void main(String[] args) {
		String s = "abcde";
		String res = s;
		int rotationC = 8;
		for(int i = 0; i < rotationC; i++) {
			char ch = res.charAt(0);
			String rest = "";
			for(int j = 1; j < res.length(); j++) {
				rest+=res.charAt(j);
			}
			res = rest + ch;
		}
		System.out.println(res);
	}
}