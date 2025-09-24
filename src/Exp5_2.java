
public class Exp5_2 {

	public static void main(String[] args) {
		
		int num = Integer.parseInt(args[0]);
		
		if(num < 3) {
			System.out.println("整数を3つ以上指定してください");
			System.out.println("プログラムを終了します");
			return;
		}
		
		int num0 = Integer.parseInt(args[0]);
		int num1 = Integer.parseInt(args[1]);
		int num2 = Integer.parseInt(args[2]);
		
		int total = num0 + num1 + num2;
		System.out.println(total);

	}

}
