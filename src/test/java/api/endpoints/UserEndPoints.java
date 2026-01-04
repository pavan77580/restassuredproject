package api.endpoints;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import api.payload.UsersPayload;

public class UserEndPoints {
	
	
	public static Response getproducts() {
		
		Response response=given()
				.contentType(ContentType.JSON)
				.when()
				.get(Routes.get_url);
				return response;
				
				
		}
		public static Response singleproduct() {
		Response response =given()
				.contentType(ContentType.JSON)
				.when()
				.get(Routes.get_singleProduct);
		return response;
		}
		public static Response allcategories() {
			Response response=given()
					.contentType(ContentType.JSON)
					.when()
					.get(Routes.get_allCategories);
			return response;}
			public static Response getelectronics() {
				Response response=given()
						.contentType(ContentType.JSON)
						.when()
						.get(Routes.get_electronics);
				return response;}
				
				
				
		public static Response postProducts() {
			UsersPayload data=new UsersPayload();
			data.setTitle("Laptop");
			data.setPrice(55000);
			data.setDescription("Rest Assured Practice");
			data.setImage("https://i.pravatar.cc");
			data.setCategory("electronics");
			Response response= given()
					.contentType(ContentType.JSON)
					.body(data)
					.when()
					.post(Routes.post_url);
			return response;
					}
				
				
	public static  Response updateproduct() {
		UsersPayload data=new UsersPayload();
		data.setTitle("Laptop Updated");
		data.setPrice(60000);
		data.setDescription("Updated via PUT");
		Response response=given()
				.contentType(ContentType.JSON)
				.body(data)
				.when()
				.put(Routes.update_url);
		return response;
	}
			
			
		
		
		
		
	}


