package h1;

public class H1_main {

	public static void main(String[] args) {

		

	}

	public static boolean isMirrorArray(int[] a, int[] b) {

		int[] newArray = new int[a.length];

		int index;

		index = 0;

		while (a.length > index) {

			newArray[index] = a[a.length - (index + 1)];

			index = index + 1;

		}
		
		index = 0;
		
		while (b.length > index) {
			
			if (b[index] == newArray[index]) {
				
				index = index +1;
				
			}
			else {
				
				return false;
	
			}
		}
		
		return true;
	}
}
