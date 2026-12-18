package stringprogram;

import java.util.Arrays;

public class AnagramString {

	public static void main(String[] args) {
		String s1 = "listen";
		String s2 = "silent";
		
		if(isAnagram(s1, s2)) {
			System.out.println("Anagram");
		}
		else {
			System.out.println("not anagram");
		}
 	}
	
	public static boolean isAnagram(String s1, String s2) {
		if(s1.length() != s2.length()) {
			return false;
		}
		s1 = s1.toLowerCase();
		s2 = s2.toLowerCase();
		
		char[] arr1 = s1.toCharArray();
		char[] arr2 = s2.toCharArray();
		
		Arrays.sort(arr1);
		Arrays.sort(arr2);
		
		return Arrays.equals(arr1, arr2);
	}

}
