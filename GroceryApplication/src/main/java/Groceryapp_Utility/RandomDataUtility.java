package Groceryapp_Utility;

import com.github.javafaker.Faker;

public class RandomDataUtility {
	Faker f=new Faker();
	public String getRandomUsername() {
		return f.name().username();
	}
	public String getRandompassword() {
		return f.internet().password();
	}
	public String getFullname() {
		return f.name().fullName();
	}
	public String getEmail() {
		return f.internet().emailAddress();
	}
	public String getPhoneNumber() {
		return f.phoneNumber().cellPhone();
	}
	public String getRandomName() {
		return f.name().firstName();
	}
	public String getRandomAddress() {
		return f.address().fullAddress();
	}

}
