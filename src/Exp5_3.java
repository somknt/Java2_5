import java.util.Random;
import java.util.Scanner;

public class Exp5_3 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		
		System.out.println("サイコロを振りますか？");
		System.out.println("振る(Y)/振らない(N)");
		String input = scanner.nextLine();
		
		if(input.equals("y")) {
			int dice = random.nextInt(6) + 1;
			System.out.println("出た目は" + dice + "です");
		}else if(input.equals("n")) {
			System.out.println("ゲームを終了します。");
		}else {
			System.out.println("YかNを入力してください");
		}
		scanner.close();
	}

}
