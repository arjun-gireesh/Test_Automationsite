package testpckg;

import org.testng.annotations.Test;

import basepckg.Base;

public class Logintest extends Base {
	
	@Test
	public void loginvalidation()
	{
		loginobj.loginmethod("student", "Password123");
	}
	
}
