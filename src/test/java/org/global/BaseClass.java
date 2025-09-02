package org.global;

import java.util.HashMap;

import org.json.simple.JSONObject;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseClass {
		
	public static  RequestSpecification requestspecification;
	public static Response response;
	//1.BaseURI
	public void baseuri(String url) {
		RestAssured.baseURI= url;
		requestspecification = RestAssured.given();
	}
	//2.header
	public void headers(String key, String value) {
		requestspecification.header(key,value);
	}
	
	//3.Query Parameter
	public void query(String name,String value) {
		requestspecification.queryParam(name,value);  //After ?
	}
	
	//4.Path Parameter
	public void path(String name, String value) {	
		requestspecification.pathParam(name,value); //Only numbers
			
	}
	
	//5.Payload
	
	public void payload1(JSONObject jsonObject) {
		requestspecification.body(jsonObject.toJSONString());	
	}
	
	public void payload2(HashMap<String, Object> hm) {
		requestspecification.body(hm);
	}
	
	//6.ResponseObject
	
	public void responseobject(String requsttype, String resources) {
		switch(requsttype) {
		case "GET":{
			response=requestspecification.request(Method.GET,resources);
			break;
		}
		case "POST":{
			response=requestspecification.request(Method.POST,resources);
			break;
		}
		case "PUT":{
			response=requestspecification.request(Method.PUT,resources);
			break;
		}
		default:{
			response=requestspecification.request(Method.DELETE, resources);
			break;
		}
			
	}
	}
	
	//7.Responsecode
	public void responsecode() {
		int statusCode = response.getStatusCode();
		System.out.println(statusCode);
		
	}
	
	//8.Responsebody
	public void responsebody() {
		String asPrettyString = response.getBody().asPrettyString();
		System.out.println(asPrettyString);
		
	}
	

}
