package in.ashokit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.ashokit.bean.TextEditor;

public class Main {
	public static void main(String[] args) {

		ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

		TextEditor editor = ctx.getBean(TextEditor.class);

		editor.writeInDocument("Spring is awesome");

	}

}
