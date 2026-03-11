package in.ashokit.bean;
// dependency class
public class SpellChecker implements Checker {
	
	public boolean check(String message) {
		return message.matches("^[A-Za-z\s]+$");
	}
}
