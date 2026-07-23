package in.ttt.loops.patterns;

public class Pattern09 {

	public static void main(String[] args) {// 100X100=10000

		System.out.println("Stated the loop");

		for (int i = 0; i <= 5; i++) {

			for (int j = 0; j <=5; j++) {
				
				if((i+j)%2==0)
				{
					System.out.print("* ");
				}
				else
				{
					System.out.print("# ");
				}

			}
			
			System.out.println();

		}
	}

}
