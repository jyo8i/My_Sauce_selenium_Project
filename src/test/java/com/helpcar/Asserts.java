package com.helpcar;

import org.testng.annotations.Test;

import junit.framework.Assert;

public class Asserts {
  @Test(priority = 1)
  public void Critical() {
	  String expected="Jyotiprakash";
	  String actual="Jyotiprkash Hotta";
	  Assert.assertEquals(actual, expected);
  }
  @Test(priority = 2 ,dependsOnMethods = "Critical",alwaysRun = true)
  public void high() {
	  boolean b1=4>2;
	  boolean b2=7<2;
	  Assert.assertTrue(b1!=b2);
  }
  
}
