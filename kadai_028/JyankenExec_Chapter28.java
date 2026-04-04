package kadai_028;

public class JyankenExec_Chapter28 {

	public static void main(String[] args) {
		Jyanken_Chapter28 game = new Jyanken_Chapter28();
		String me = game.getMyChoice();
		String computer = game.getRandom();
		game.playGame(me,computer);
	}

}
