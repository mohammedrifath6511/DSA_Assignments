package Searching;

public class SearchInString {
	public static void main(String[] args) {
		String nmaeString = "Rifath";
		char ch = 'a';
		System.out.println(searchInString(nmaeString, ch));
	}
	
	static String searchInString(String name, char tar) {
		if(name.length() == 0) {
			return null;
		}
		for(char index = 0; index<name.length(); index ++) {
			if(name.charAt(index) == tar) {
				String find = name.substring(index, index+1);
				return find;
			}
		}
		return null;
	}
}
