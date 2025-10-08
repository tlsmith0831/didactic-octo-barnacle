package Chapter;

public class Supp {
	public static void main(String[] args) {
		
		for (int i = 1; i <= 100; i++) {
			System.out.print((int) (Math.random() * 100 + 1) +
					" ");
			if (i % 20 == 0)
				System.out.println();
		}

	}

}
