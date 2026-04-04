package kadai_028;

import java.util.HashMap;
import java.util.Scanner;

public class Jyanken_Chapter28 {
	public String getMyChoice() {
		Scanner scanner = new Scanner(System.in);
		String myChoice = "";
		boolean choice = false;
		
		while (choice == false) {
			System.out.println ("グ=r、チョキ=s、パ=p");
			System.out.println ("自分のじゃんけんの手を入力しましょう");
			myChoice = scanner.next();
			
			if (myChoice.equals("r") || myChoice.equals("s") || myChoice.equals("p")) {
				choice = true;
			} else {
				System.out.println("正しいじゃんけんの手を入力しましょう");
			}
		}
		return myChoice;
	}
	
	public String getRandom() {
		String [] opponentChoice = {"r","s","p"}; 
		int hands = (int)(Math.floor(Math.random() * 3));
		return opponentChoice[hands];
	}
	
	public void playGame(String myChoice, String opponentChoice) {
		HashMap<String,String> jyanken = new HashMap<String,String>();
		
		jyanken.put("r","グ");
		jyanken.put("s","チョキ");
		jyanken.put("p","パー");
		
		if (myChoice.equals(opponentChoice)) {
	        System.out.println("あいこです");
		}	else if ((myChoice.equals("r") && opponentChoice.equals("s")) ||
				(myChoice.equals("s") && opponentChoice.equals("p")) ||
				(myChoice.equals("p") && opponentChoice.equals("r"))) {
		            System.out.println("自分の勝ちです");
		} else {
			System.out.println("自分の負けです");
		}
	}
}
