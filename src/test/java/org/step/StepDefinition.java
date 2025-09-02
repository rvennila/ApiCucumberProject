package org.step;

import org.global.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseClass {
	public static BaseClass bs=new BaseClass();
	
	@Given("User as a given baseUri")
	public void user_as_a_given_base_uri() {
		bs.baseuri("https://reqres.in/");
		bs.headers("x-api-key"," reqres-free-v1");
		
	    
	}

	@When("User enter with queryparameter")
	public void user_enter_with_queryparameter() {
		bs.query("page","2");
	   
	}

	@When("User creates the response object")
	public void user_creates_the_response_object() {
	   bs.responseobject("GET","api/users");
	}

	@Then("User validate from statuscode and jsonbody")
	public void user_validate_from_statuscode_and_jsonbody() {
		bs.responsecode();
		bs.responsebody();
	    
	}

}
