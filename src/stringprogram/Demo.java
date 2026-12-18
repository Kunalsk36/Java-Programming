package stringprogram;

public class Demo {

	public static void main(String[] args) {
		String s = "abcdef";
		String res = "";
		int rotationC = 12;
		
		rotationC = rotationC % s.length();
		
		for(int i = rotationC; i < s.length(); i++) {
			res = res+s.charAt(i);
		}
		
		for(int i = 0; i < rotationC; i++) {
			res = res+s.charAt(i);
		}
		System.out.println(res);
	}

}
