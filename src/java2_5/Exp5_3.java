package java2_5;
import java.util.Random;
import java.util.Scanner;


public class Exp5_3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		int saikoro = rand.nextInt(6)+1;
		
		System.out.println("サイコロを振りますか？(振る：F）（振らない：N）");
		String num = sc.nextLine();
		if(num.equals("N")) {
			System.out.println("サイコロを振らずに終了します");
			return;
		}else if(num.equals("F")) {
			System.out.println("出た目は"+saikoro+"です。");
		}else { 
			System.out.println("FかNを入力してください");
		}
		sc.close();
	}
}
