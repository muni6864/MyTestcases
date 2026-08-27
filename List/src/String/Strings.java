package String;

public class Strings {

	public static void main(String[] args) {
		String text="Java Programming";
		
		System.out.println("String length="+text.length());
	 
		System.out.println("Print charector at index 10="+text.charAt(10));
		
		System.out.println("--- Reversed String----");
		 StringBuilder reversed = new StringBuilder();

	        for (int i = text.length() - 1; i >= 0; i--) {
	            reversed.append(text.charAt(i));
	        }

	        System.out.println(reversed);
	    }
		
	

}
