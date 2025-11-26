package h2;

public class H2_main {

	public static void main(String[] args) {

		
		
	}

	public static boolean compareArrays(int[] a, int[] b) {

		int index;

		index = 0;

		if (a.length != b.length) {

			return false;

		} else {

			while (a.length > index) {

				if (a[index] == b[index]) {

					index = index + 1;

				} else {

					return false;

				}
			}

			return true;

		}
	}

}
