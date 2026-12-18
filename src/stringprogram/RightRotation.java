package stringprogram;

public class RightRotation {
	public static void main(String[] args) {
		String s = "abcde";
		String res = "";
		int rotationC = 3;
		rotationC = rotationC % s.length();
		int start = s.length() - rotationC;
		for(int i = start; i < s.length(); i++) {
			res = res+s.charAt(i);
		}
		
		for(int i = 0; i < start; i++) {
			res = res+s.charAt(i);
		}
		System.out.println(res);
	}

}
