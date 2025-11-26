package h3;

public class H3_main {

	public static void main(String[] args) {

		

	}

	public static boolean compareArraysVal(int[] a, int[] b) {

		int m;
		int n;
		int i;

		int[] ArrayA = a.clone();
		int[] ArrayB = b.clone();

		if (a.length != b.length) {

			return false;

		} else {

			for (int z = 0; z < a.length; z++) {

				m = ArrayA[z];
				i = z + 1;
				n = z;

				while (i < a.length) {

					if (m > ArrayA[i]) {

						m = ArrayA[i];
						n = i;

					}

					i++;

				}

				ArrayA[n] = ArrayA[z];
				ArrayA[z] = m;
			}

			for (int z = 0; z < b.length; z++) {

				m = ArrayB[z];
				i = z + 1;
				n = z;

				while (i < b.length) {

					if (m > ArrayB[i]) {

						m = ArrayB[i];
						n = i;

					}

					i++;

				}

				ArrayB[n] = ArrayB[z];
				ArrayB[z] = m;
			}

			i = 0;

			while (ArrayA.length > i) {

				if (ArrayA[i] == ArrayB[i]) {

					i++;

				} else {

					return false;

				}
			}

			return true;

		}
	}
}
