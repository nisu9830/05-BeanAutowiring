package in.ashokit.bean;
// dependent class / target class
public class TextEditor {
	Checker  checker;
	
	// constructor
	public TextEditor(Checker checker) {
		this.checker = checker;
	}
	
	public void writeInDocument(String message) {
		if (checker.check(message))
			System.out.println(message + " written to the document....");
		else
			System.out.println(message + " has spell mistakes");
	}
}
