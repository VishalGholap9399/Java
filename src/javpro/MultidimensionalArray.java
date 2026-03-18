package javpro;

public class MultidimensionalArray {
	public static void main(String[] args) {
		int[][] MYnum = { { 1, 2, 3, }, { 5, 6, 7, }, { 8, 9, 1, } };

//		System.out.println(MYnum[2][0]);
		for (int row = 0; row < MYnum.length; row++) {
			for (int col = 0; col < MYnum[row].length; col++) {
//				System.out.print(MYnum[row][col] + " ");
			}
			System.out.println();
		}

//		Another Example
		for (int arr[] : MYnum) {
			for (int x : arr) {
				System.out.print(x);
			}
			System.out.println();
		}
//		Another Example
		int myNum[] = { 1, 2, 3, 4, 5 };
		int myNumTotal = 0;
		for (int i = 0; i < myNum.length; i++) {

			myNumTotal = myNumTotal + myNum[i];
		}
		System.out.println(myNumTotal);
		
//		Another Example
		
	}

}
