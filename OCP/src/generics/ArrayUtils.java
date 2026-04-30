package generics;

public class ArrayUtils {
	
	
	public static <T> void printArray(T[] array) {
		for(T element: array) {
			System.out.println(element);
		}
	}
	
	public static <T> void printArray() {
		
	}
	
	public ArrayUtils() {};
	public ArrayUtils(int x) {};

	public static void main(String[] args) {
		
		System.out.println(System.getProperty("java.version"));
		
		// TODO Auto-generated method stub

	}

}
