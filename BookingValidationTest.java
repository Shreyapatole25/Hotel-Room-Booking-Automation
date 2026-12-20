package com.hoteltest;

import org.testng.annotations.Test; 
//import org.junit.jupiter.api.Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;

public class BookingValidationTest extends BaseTest {
	 @DataProvider(name = "emailData") 
	 public Object[][] getEmailData() {  
		 return new Object[][] { 
			 {"rahul@gmail.com"},
			 {"test@yahoo.com"},
			 {"abc@hotmail.com"}, 
			 {"invalid-email"}, 
			 {"test@"} 
		 }; 
		 } 
	    @Test
	    (dataProvider="emailData", priority = 1)
	    public void emailDataTest(String email) {
	    	System.out.println("Testing email: " + email); 
	    	  Assert.assertNotNull(email); 
	    	  Assert.assertTrue(email.length() > 0);
	    	  } 
	    @Test(priority = 2) 
	    public void verifyWebsiteTitle() { 
	    	String title = driver.getTitle(); 
	    	Assert.assertNotNull(title); 
	    	Assert.assertFalse(title.isEmpty());
	    	} 
		 }