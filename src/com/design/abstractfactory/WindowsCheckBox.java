package com.design.abstractfactory;

public class WindowsCheckBox implements Checkbox {

	@Override
	public void paint() {
		System.out.println("Windows check box created");
	}

}
