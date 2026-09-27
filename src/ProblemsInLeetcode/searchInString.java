package ProblemsInLeetcode;

public class searchInString {
	public static void main(String[] args) {
		String nameString="";
		char ch = 'r';
//		System.out.println(searchInstring(nameString, ch));
		System.out.println(searchUsingForEachLoop(nameString, ch));
	}
	
	static boolean searchUsingForEachLoop(String name, char ch) {
		if(name.length() ==0) {
			return false;
		}
		for(char value : name.toCharArray()) {
			if(value == ch) {
				return true;
			}
		}
		return false;
	}
	
	
	
//	static boolean searchInstring(String name, char ch) {
//		if(name.length()==0) {
//			return false;
//		}
//		for(int i=0; i<name.toLowerCase().length();i++) {
//			if(name.charAt(i) == ch) {
//				return true;
//			}
//		}
//		return false;
//	}
}